package in.woodgram.hisabdost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

data class Entry(val title: String, val amount: Double, val account: String, val isIncome: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HisabApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HisabApp() {
    var account by remember { mutableStateOf("Woodgram Furniture") }
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var income by remember { mutableStateOf(true) }
    val entries = remember { mutableStateListOf<Entry>() }
    val currency = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
    val balance = entries.filter { it.account == account }.sumOf { if (it.isIncome) it.amount else -it.amount }

    MaterialTheme {
        Scaffold(topBar = { TopAppBar(title = { Text("Woodgram Hisab Dost") }) }) { pad ->
            LazyColumn(Modifier.padding(pad).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    Text("खाता चुनें", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("Woodgram Furniture", "AK Timber", "Personal").forEach {
                            FilterChip(selected = account == it, onClick = { account = it }, label = { Text(it) })
                        }
                    }
                }
                item {
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(18.dp)) {
                            Text("$account • Current balance")
                            Text(currency.format(balance), style = MaterialTheme.typography.headlineMedium)
                            Text("Opening balance: ₹0")
                        }
                    }
                }
                item { Text("नया लेन-देन", style = MaterialTheme.typography.titleLarge) }
                item {
                    OutlinedTextField(title, { title = it }, label = { Text("विवरण / ग्राहक / सप्लायर") }, modifier = Modifier.fillMaxWidth())
                }
                item {
                    OutlinedTextField(amount, { amount = it }, label = { Text("रकम (₹)") }, modifier = Modifier.fillMaxWidth())
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(income, { income = true }, label = { Text("जमा / बिक्री") })
                        FilterChip(!income, { income = false }, label = { Text("खर्च / खरीद") })
                    }
                }
                item {
                    Button(onClick = {
                        val value = amount.toDoubleOrNull()
                        if (title.isNotBlank() && value != null && value > 0) {
                            entries.add(0, Entry(title.trim(), value, account, income))
                            title = ""; amount = ""
                        }
                    }, modifier = Modifier.fillMaxWidth()) { Text("लेन-देन जोड़ें") }
                }
                item { Text("हाल के लेन-देन", style = MaterialTheme.typography.titleLarge) }
                if (entries.filter { it.account == account }.isEmpty()) {
                    item { Text("अभी कोई लेन-देन नहीं है। शुरुआती बैलेंस ₹0 है।") }
                } else {
                    items(entries.filter { it.account == account }) { e ->
                        ListItem(
                            headlineContent = { Text(e.title) },
                            supportingContent = { Text(if (e.isIncome) "जमा" else "खर्च") },
                            trailingContent = { Text((if (e.isIncome) "+" else "−") + currency.format(e.amount)) }
                        )
                        HorizontalDivider()
                    }
                }
                item { Text("V1 starter: Local demo ledger. Persistent database and Firebase sync are next integration steps.", style = MaterialTheme.typography.bodySmall) }
            }
        }
    }
}
