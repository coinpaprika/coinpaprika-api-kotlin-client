package com.coinpaprika.apiclient

import com.coinpaprika.apiclient.entity.PersonEntity
import com.coinpaprika.apiclient.entity.TweetEntity
import retrofit2.http.GET
import retrofit2.http.Path

interface PeopleService {
    /**
     * Returns one person by id.
     *
     * The CoinPaprika API no longer serves `GET /v1/people/{id}`, so this call
     * fails with HTTP 404. It will be removed in the next major version. The
     * `team` array on [CoinsService.getCoin] and the `people` array in search
     * results still carry people data.
     */
    @Deprecated(
        message = "The API no longer serves /v1/people/{id}; calls fail with 404. Will be removed in the next major version."
    )
    @GET("people/{id}/")
    suspend fun getPerson(@Path("id") id: String): PersonEntity

    @GET("people/{id}/twitter/")
    suspend fun getTweets(@Path("id") id: String): List<TweetEntity>
}