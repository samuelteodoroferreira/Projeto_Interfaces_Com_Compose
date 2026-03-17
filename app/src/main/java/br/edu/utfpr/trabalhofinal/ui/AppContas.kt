package br.edu.utfpr.trabalhofinal.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.edu.utfpr.trabalhofinal.ui.conta.form.FormularioContaScreen
import br.edu.utfpr.trabalhofinal.ui.conta.lista.ListaContasScreen
import kotlinx.coroutines.delay

private object Screens {
    const val SPLASH = "splash"
    const val LISTA_CONTAS = "listaContas"
    const val FORMULARIO_CONTA = "formularioConta"
}

object Arguments {
    const val ID_CONTA = "idConta"
}

private object Routes {
    const val SPLASH = Screens.SPLASH
    const val LISTA_CONTAS = Screens.LISTA_CONTAS
    const val FORMULARIO_CONTA = "${Screens.FORMULARIO_CONTA}?${Arguments.ID_CONTA}={${Arguments.ID_CONTA}}"
}

@Composable
fun AppContas(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screens.SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Routes.SPLASH) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Routes.LISTA_CONTAS) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }
        composable(route = Routes.LISTA_CONTAS) {
            ListaContasScreen(
                onAdicionarPressed = {
                    navController.navigate(Screens.FORMULARIO_CONTA)
                },
                onContaPressed = { conta ->
                    navController.navigate("${Screens.FORMULARIO_CONTA}?${Arguments.ID_CONTA}=${conta.id}")
                }
            )
        }
        composable(
            route = Routes.FORMULARIO_CONTA,
            arguments = listOf(
                navArgument(name = Arguments.ID_CONTA) { type = NavType.StringType; nullable = true }
            )
        ) {
            FormularioContaScreen(
                onVoltarPressed = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun SplashScreen(
    modifier: Modifier = Modifier,
    onFinished: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(1500)
        onFinished()
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Filled.AccountBalanceWallet,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(80.dp)
        )
        Text(
            text = "Gerenciador de Contas",
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        )
        Text(
            text = "Carregando...",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        CircularProgressIndicator(
            modifier = Modifier
                .size(48.dp)
                .align(Alignment.CenterHorizontally),
            strokeWidth = 4.dp
        )
    }
}