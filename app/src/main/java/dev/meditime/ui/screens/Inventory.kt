package dev.meditime.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.meditime.data.entities.*
import dev.meditime.domain.usecases.*
import dev.meditime.ui.Model
import dev.meditime.ui.State
import dev.meditime.ui.components.*
import dev.meditime.ui.theme.*
import java.time.*
import java.time.format.DateTimeFormatter


@Composable fun Inventory(vm: Model,s: State,m: Medicine,plans: List<MedicineSchedule>,go:(String)->Unit) {
    var offer by rememberSaveable {mutableStateOf(false)}
    if(offer) Confirm("Record a refill expense?","Enter the purchase amount in Expenses.",{offer=false}){go("form/Expense/0")}
    var action by rememberSaveable { mutableStateOf("") }
    var value by rememberSaveable { mutableStateOf("") }
    var history by rememberSaveable { mutableStateOf(false) }
    val rate=plans.sumOf {
        when(it.frequency) {
            "Hourly" -> 24.0/it.interval
            "Every N days" -> 1.0/it.interval
            "Weekdays" -> Integer.bitCount(it.weekdays)/7.0
            "One time" -> 0.0
            else -> 1.0
        }
    }
    Panel {
        Heading("Stock · "+m.stock.amount())
        if(m.low) Text(if(m.stock==0L) "Out of stock" else "Low stock",color=MaterialTheme.colorScheme.error)
        Text(m.consumption.amount()+" per dose · alert at "+m.threshold.amount())
        if(rate>0 && m.consumption>0) Hint("About "+(m.stock/(rate*m.consumption)).toLong()+" days at scheduled usage")
        if(!m.deleted) {
            Link("Refill",Icons.Rounded.Add){action="Refill";value=""}
            Link("Correct stock"){action="Set stock";value=m.stock.amount()}
        }
        Link(if(history) "Hide transactions" else "Refill and stock history"){history=!history}
        if(history) s.data.transactions.filter { it.medicineId==m.id }.forEach {
            Text(it.reason+" · "+it.change.amount())
            Hint(it.timestamp.date().toString()+" "+clock(it.timestamp))
        }
    }
    if(action!="") {
        val amount=units(value)
        val refill=action=="Refill"
        AlertDialog(onDismissRequest={action=""},title={Heading(action)},
            text={Field(if(refill) "Quantity to add" else "New balance",value){value=it}},
            confirmButton={TextButton({
                action=""
                vm.perform({offer=refill}) { inventory(m.id,amount!!,refill,m.stock) }
            },enabled=amount!=null && (!refill || amount>0)){Text("Confirm")}},
            dismissButton={TextButton({action=""}){Text("Cancel")}})
    }
}
