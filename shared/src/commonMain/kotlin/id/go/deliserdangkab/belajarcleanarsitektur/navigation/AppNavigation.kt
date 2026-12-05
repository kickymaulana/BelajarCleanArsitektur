package id.go.deliserdangkab.belajarcleanarsitektur.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import id.go.deliserdangkab.belajarcleanarsitektur.home.HomeScreen
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import id.go.deliserdangkab.belajarcleanarsitektur.posts.PostsRoute
import id.go.deliserdangkab.belajarcleanarsitektur.posts.PostsViewModel
import id.go.deliserdangkab.belajarcleanarsitektur.users.UsersRoute
import id.go.deliserdangkab.belajarcleanarsitektur.users.UsersViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppNavigation() {


    val backStack = remember {
        mutableStateListOf<AppRoute>(AppRoute.Home)
    }

    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        onBack = {
            if (backStack.size > 1) {
                backStack.removeAt(backStack.lastIndex)
            }
        },
        entryProvider = entryProvider {
            entry<AppRoute.Home> {
                HomeScreen(
                    onPostsClick = { backStack.add(AppRoute.Posts) },
                    onUsersClick = { backStack.add(AppRoute.Users) },
                )
            }

            entry<AppRoute.Posts> {
                val viewModel: PostsViewModel = koinViewModel()
                PostsRoute(
                    viewModel = viewModel,
                    onBackClick = {
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.lastIndex)
                        }
                    },
                )
            }

            entry<AppRoute.Users> {
                val usersViewModel: UsersViewModel = koinViewModel()

                UsersRoute(
                    viewModel = usersViewModel,
                    onBackClick = {
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.lastIndex)
                        }
                    },
                )
            }
        }
    )
}