package com.keyboardkit.demo

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType

@Suppress("AssignedValueIsNeverRead")
@Composable
fun ColumnScope.DemoTextFields( capitalizationMode: State<KeyboardCapitalization>) {
    var text by remember { mutableStateOf("") }
    var textEmail by remember { mutableStateOf("") }
    var textMultiline by remember { mutableStateOf("") }
    var textNumberPad by remember { mutableStateOf("") }
    var textURL by remember { mutableStateOf("") }
    var textWebSearch by remember { mutableStateOf("") }

    OutlinedTextField(
        text, { text = it },
        label = { Text(stringResource(R.string.text_field_plain)) },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = options(capitalizationMode.value),
    )

    OutlinedTextField(
        textEmail, { textEmail = it },
        label = { Text(stringResource(R.string.text_field_email)) },
        keyboardOptions =  options(capitalizationMode.value, KeyboardType.Email, ImeAction.Next),
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        textNumberPad, { textNumberPad = it },
        label = { Text(stringResource(R.string.text_field_number_pad)) },
        keyboardOptions =  options(capitalizationMode.value, KeyboardType.Number, ImeAction.Done),
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        textURL, { textURL = it },
        label = { Text(stringResource(R.string.text_field_url)) },
        keyboardOptions = options(capitalizationMode.value, KeyboardType.Uri, ImeAction.Go),
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        textWebSearch, { textWebSearch = it },
        label = { Text(stringResource(R.string.text_field_web_search)) },
        keyboardOptions = options(capitalizationMode.value, imeAction = ImeAction.Search),
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        textMultiline, { textMultiline = it },
        label = { Text(stringResource(R.string.text_field_multiline)) },
        keyboardOptions = options(capitalizationMode.value),
        maxLines = 4, modifier = Modifier.fillMaxWidth()
    )
}
/** Keyboard options, where the IME actions make the keyboard show different return keys, like a search key. */
private fun options(capitalization: KeyboardCapitalization, type: KeyboardType = KeyboardType.Text, imeAction: ImeAction = ImeAction.Default): KeyboardOptions {
    return KeyboardOptions(keyboardType = type, capitalization = capitalization, imeAction = imeAction)
}
