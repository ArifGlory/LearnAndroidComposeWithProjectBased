package com.gunder.market.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gunder.market.R
import com.gunder.market.model.ListTopMenu
import com.gunder.market.ui.theme.MarketTheme


@Composable
fun TopMenu(modifier: Modifier = Modifier,listTopMenu: ListTopMenu) {
    Row(
        modifier.padding(8.dp)
            .height(IntrinsicSize.Max)
    ) {
        Image(painter = painterResource(id = listTopMenu.imgTopBar), contentDescription = null,modifier.size(40.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun TopMenuPreview() {
    MarketTheme {
        TopMenu(listTopMenu = ListTopMenu(R.drawable.gopay,R.string.txt_gopay,R.string.txt_dummy_gopay))
    }
}