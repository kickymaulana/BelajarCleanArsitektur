package id.go.deliserdangkab.belajarcleanarsitektur.di

import id.go.deliserdangkab.belajarcleanarsitektur.data.posts.PostsApi
import id.go.deliserdangkab.belajarcleanarsitektur.data.posts.PostsRepositoryImpl
import id.go.deliserdangkab.belajarcleanarsitektur.data.remote.createHttpClient
import id.go.deliserdangkab.belajarcleanarsitektur.data.users.UsersApi
import id.go.deliserdangkab.belajarcleanarsitektur.data.users.UsersRepositoryImpl
import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.GetPostsUseCase
import id.go.deliserdangkab.belajarcleanarsitektur.domain.posts.PostsRepository
import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.GetUsersUseCase
import id.go.deliserdangkab.belajarcleanarsitektur.domain.users.UsersRepository
import id.go.deliserdangkab.belajarcleanarsitektur.posts.PostsViewModel
import id.go.deliserdangkab.belajarcleanarsitektur.users.UsersViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { createHttpClient() }

    single { PostsApi(get()) }
    single { UsersApi(get()) }

    single<PostsRepository> { PostsRepositoryImpl(get()) }
    single<UsersRepository> { UsersRepositoryImpl(get()) }

    factory { GetPostsUseCase(get()) }
    factory { GetUsersUseCase(get()) }

    viewModel { PostsViewModel(get()) }
    viewModel { UsersViewModel(get()) }
}