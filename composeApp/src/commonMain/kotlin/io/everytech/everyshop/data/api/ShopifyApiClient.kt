package io.everytech.everyshop.data.api

import io.everytech.everyshop.config.ShopifyConfig
import io.everytech.everyshop.data.api.dto.AllProductsResponse
import io.everytech.everyshop.data.api.dto.CollectionsResponse
import io.everytech.everyshop.data.api.dto.ProductsResponse
import io.everytech.everyshop.util.Result
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

/**
 * Shopify Storefront API client.
 * 
 * 🎯 EXTENSION POINT: Add custom API calls here
 */
class ShopifyApiClient {
    
    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }
    
    /**
     * Get collections from Shopify.
     */
    suspend fun getCollections(first: Int = 10): Result<CollectionsResponse> {
        return try {
            val query = """
                query {
                  collections(first: $first) {
                    edges {
                      node {
                        id
                        title
                        description
                        handle
                        image {
                          url
                          altText
                        }
                      }
                    }
                  }
                }
            """.trimIndent()
            
            val response = httpClient.post(ShopifyConfig.storefrontApiUrl) {
                contentType(ContentType.Application.Json)
                header("X-Shopify-Storefront-Access-Token", ShopifyConfig.STOREFRONT_TOKEN)
                setBody(mapOf("query" to query))
            }
            
            Result.Success(response.body<CollectionsResponse>())
        } catch (e: Exception) {
            Result.Error(e, "Failed to fetch collections: ${e.message}")
        }
    }
    
    /**
     * Get all products.
     */
    suspend fun getProducts(first: Int = 50): Result<AllProductsResponse> {
        return try {
            val query = """
                query {
                  products(first: $first) {
                    edges {
                      node {
                        id
                        title
                        description
                        handle
                        vendor
                        productType
                        availableForSale
                        tags
                        priceRange {
                          minVariantPrice {
                            amount
                            currencyCode
                          }
                          maxVariantPrice {
                            amount
                            currencyCode
                          }
                        }
                        images(first: 5) {
                          edges {
                            node {
                              url
                              altText
                            }
                          }
                        }
                        variants(first: 10) {
                          edges {
                            node {
                              id
                              title
                              availableForSale
                              price {
                                amount
                                currencyCode
                              }
                              selectedOptions {
                                name
                                value
                              }
                              image {
                                url
                                altText
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
            """.trimIndent()
            
            val response = httpClient.post(ShopifyConfig.storefrontApiUrl) {
                contentType(ContentType.Application.Json)
                header("X-Shopify-Storefront-Access-Token", ShopifyConfig.STOREFRONT_TOKEN)
                setBody(mapOf("query" to query))
            }
            
            Result.Success(response.body<AllProductsResponse>())
        } catch (e: Exception) {
            Result.Error(e, "Failed to fetch products: ${e.message}")
        }
    }
    
    /**
     * Get products by collection.
     */
    suspend fun getProductsByCollection(
        collectionHandle: String,
        first: Int = 20
    ): Result<ProductsResponse> {
        return try {
            val query = """
                query {
                  collection(handle: "$collectionHandle") {
                    products(first: $first) {
                      edges {
                        node {
                          id
                          title
                          description
                          vendor
                          availableForSale
                          tags
                          images(first: 5) {
                            edges {
                              node {
                                url
                                altText
                              }
                            }
                          }
                          variants(first: 10) {
                            edges {
                              node {
                                id
                                title
                                availableForSale
                                price {
                                  amount
                                  currencyCode
                                }
                                selectedOptions {
                                  name
                                  value
                                }
                                image {
                                  url
                                  altText
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
            """.trimIndent()
            
            val response = httpClient.post(ShopifyConfig.storefrontApiUrl) {
                contentType(ContentType.Application.Json)
                header("X-Shopify-Storefront-Access-Token", ShopifyConfig.STOREFRONT_TOKEN)
                setBody(mapOf("query" to query))
            }
            
            Result.Success(response.body<ProductsResponse>())
        } catch (e: Exception) {
            Result.Error(e, "Failed to fetch products: ${e.message}")
        }
    }
}
