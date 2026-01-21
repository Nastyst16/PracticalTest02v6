package ro.pub.cs.systems.eim.practivaltest02v6.general

import android.R
import java.sql.Timestamp

data class BitcoinInformation(
    val timestamp: String,
    val bitcoin_value: String

) {
    // MODIFICARE: Folosim \n (New Line) in loc de virgula
    override fun toString(): String {
        return "Bitcoin: $bitcoin_value\n"
    }
}