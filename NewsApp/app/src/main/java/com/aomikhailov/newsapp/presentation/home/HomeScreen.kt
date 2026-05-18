package com.aomikhailov.newsapp.presentation.home

import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.paging.compose.LazyPagingItems
import com.aomikhailov.newsapp.domain.model.Article
import com.aomikhailov.newsapp.presentation.Dimens.MediumPadding
import com.aomikhailov.newsapp.presentation.common.ArticlesList


@Composable
fun HomeScreen(articles: LazyPagingItems<Article>, navigate: (String) -> Unit) {
    val titles by remember {
        derivedStateOf{
            if (articles.itemCount > 10){
                articles.itemSnapshotList.items
                    .slice(IntRange(start = 0, endInclusive = 9))
                    .joinToString(separator = " \uD83d\uDFE5 ") {it.title}
            } else{
                ""
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = MediumPadding)
            .statusBarsPadding()
    ) {
        Text(text = titles, modifier = Modifier.fillMaxWidth().padding(start = MediumPadding)
            .basicMarquee(), fontSize = 12.sp)
        Spacer(modifier = Modifier.height(MediumPadding))
        ArticlesList(articles=articles) { }
    }
}