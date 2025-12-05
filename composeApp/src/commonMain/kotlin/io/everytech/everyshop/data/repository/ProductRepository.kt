package io.everytech.everyshop.data.repository

import io.everytech.everyshop.data.api.ShopifyApiClient
import io.everytech.everyshop.data.mapper.toDomain
import io.everytech.everyshop.domain.model.Collection
import io.everytech.everyshop.domain.model.Product
import io.everytech.everyshop.util.Result

interface ProductRepository {
    suspend fun getCollections(): Result<List<Collection>>
    suspend fun getProducts(): Result<List<Product>>
    suspend fun getProductsByCollection(collectionHandle: String): Result<List<Product>>
}

class ProductRepositoryImpl(
    private val apiClient: ShopifyApiClient
) : ProductRepository {
    
    override suspend fun getCollections(): Result<List<Collection>> {
        return when (val result = apiClient.getCollections()) {
            is Result.Success -> {
                val collections = result.data.data.collections.edges.map { it.node.toDomain() }
                Result.Success(collections)
            }
            is Result.Error -> result
        }
    }
    
    override suspend fun getProducts(): Result<List<Product>> {
        return when (val result = apiClient.getProducts()) {
            is Result.Success -> {
                val products = result.data.data.products.edges.map { edge -> edge.node.toDomain() }
                Result.Success(products)
            }
            is Result.Error -> result
        }
    }
    
    override suspend fun getProductsByCollection(collectionHandle: String): Result<List<Product>> {
        return when (val result = apiClient.getProductsByCollection(collectionHandle)) {
            is Result.Success -> {
                val products = result.data.data.collection.products.edges.map { it.node.toDomain() }
                Result.Success(products)
            }
            is Result.Error -> result
        }
    }
}
