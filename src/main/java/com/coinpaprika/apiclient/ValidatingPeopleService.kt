package com.coinpaprika.apiclient

import com.coinpaprika.apiclient.entity.PersonEntity
import com.coinpaprika.apiclient.entity.TweetEntity

/**
 * Wraps a [PeopleService] so every id is validated by [PathId] before
 * the underlying Retrofit call is made.
 */
class ValidatingPeopleService(private val delegate: PeopleService) : PeopleService {
    @Suppress("OVERRIDE_DEPRECATION")
    override suspend fun getPerson(id: String): PersonEntity {
        PathId.require(id)
        @Suppress("DEPRECATION")
        return delegate.getPerson(id)
    }

    override suspend fun getTweets(id: String): List<TweetEntity> {
        PathId.require(id)
        return delegate.getTweets(id)
    }
}

/**
 * Wraps this [PeopleService] with id validation.
 *
 * Deprecated together with [PeopleService.getPerson]: the CoinPaprika API no
 * longer serves `GET /v1/people/{id}`, and it will be removed in the next major
 * version.
 */
@Deprecated(
    message = "The API no longer serves /v1/people/{id}; calls fail with 404. Will be removed in the next major version."
)
fun PeopleService.withIdValidation(): PeopleService = ValidatingPeopleService(this)
