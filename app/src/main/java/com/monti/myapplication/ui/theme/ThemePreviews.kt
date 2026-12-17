package com.monti.myapplication.ui

import com.monti.myapplication.ui.components.KitSearchBar
import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

import com.monti.myapplication.ui.components.KitButton
import com.monti.myapplication.ui.components.KitButtonStyle
import com.monti.myapplication.ui.components.Status
import com.monti.myapplication.ui.components.StatusChip
import com.monti.myapplication.ui.theme.AppTheme
import com.monti.myapplication.ui.components.KitTextField
import com.monti.myapplication.ui.components.KitCard
import androidx.compose.material3.Text

@Preview(name = "Light", showBackground = true)
@Preview(
    name = "Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton("Filled", onClick = {})
                KitButton(
                    "Tonal",
                    onClick = {},
                    style = KitButtonStyle.Tonal
                )
                KitButton(
                    "Outlined",
                    onClick = {},
                    style = KitButtonStyle.Outlined
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldNormalPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "Juan",
                onValueChange = {},
                label = "Name"
            )
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldErrorPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "juan@",
                onValueChange = {},
                label = "Email",
                errorMessage = "Please enter a valid email address"
            )
        }
    }
}
@ThemePreviews
@Composable
private fun KitCardCollapsedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "My Profile",
                subtitle = "Personal Information",
                expanded = false,
                onExpandedChange = {},
                details = {
                    Text("This is the card detail.")
                }
            )
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardExpandedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "My Profile",
                subtitle = "Personal Information",
                expanded = true,
                onExpandedChange = {},
                details = {
                    Text("Name: Juan")
                    Text("Email: juan@example.com")
                    Text("Status: Active")
                }
            )
        }
    }
}

@ThemePreviews
@Composable
private fun KitSearchBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitSearchBar(
                value = "Android Compose",
                onValueChange = {}
            )
        }
    }
}

@ThemePreviews
@Composable
private fun KitSearchBarEmptyPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitSearchBar(
                value = "",
                onValueChange = {}
            )
        }
    }
}