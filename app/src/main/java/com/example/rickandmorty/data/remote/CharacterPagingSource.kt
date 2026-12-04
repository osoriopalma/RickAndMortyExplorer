package com.example.rickandmorty.data.remote

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.rickandmorty.data.mapper.toDomain
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.domain.model.CharacterFilter
import retrofit2.HttpException
import java.util.concurrent.CancellationException

class CharacterPagingSource(private val api: RickAndMortyApi,
    private val filter: CharacterFilter
) : PagingSource<Int, Character>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        val page = params.key ?: STARTING_PAGE
        return try {
            val response = api.getCharacters(
                page = page,
                name = filter.name.trim().ifBlank { null },
                status = filter.status?.apiValue,
                species = filter.species
            )
            LoadResult.Page(
                data = response.results.map {it.toDomain()},
                prevKey =  if (page == STARTING_PAGE) null else page - 1,
                nextKey =  if (response.info.next == null) null else page + 1
            )
        } catch (e: HttpException){
            // La API responde 404 cuando no hay resultados: es lista vacía, no error
            if (e.code() == 404) LoadResult.Page(emptyList(), prevKey = null, nextKey = null)
            else LoadResult.Error(e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
    override fun getRefreshKey(state: PagingState<Int, Character>): Int? =
        state.anchorPosition?.let { anchor ->
            val closest = state.closestPageToPosition(anchor)
            closest?.prevKey?.plus(1) ?: closest?.nextKey?.minus(1)
        }

    companion object {
        const val STARTING_PAGE = 1
        const val PAGE_SIZE = 20
    }
}