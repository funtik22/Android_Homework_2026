package com.aomikhailov.newsapp.presentation.onboarding.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.aomikhailov.newsapp.R
import com.aomikhailov.newsapp.presentation.Dimens.MediumPadding
import com.aomikhailov.newsapp.presentation.Dimens.OnBoardingTextPadding
import com.aomikhailov.newsapp.presentation.onboarding.Page
import com.aomikhailov.newsapp.presentation.onboarding.pages
import com.aomikhailov.newsapp.ui.theme.NewsAppTheme

@Composable
fun OnBoardingPage(modifier: Modifier = Modifier,
                   page: Page
) {
    Column(modifier = modifier) {
        Image(modifier = Modifier.fillMaxWidth().fillMaxHeight(fraction = 0.6f),
            painter = painterResource(id = page.image), contentDescription = page.title,
            contentScale = ContentScale.Crop)

        Spacer(modifier = Modifier.height(MediumPadding))
        Text(text = page.title, modifier = Modifier.padding(horizontal = OnBoardingTextPadding),
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
            color = colorResource(id = R.color.text_title)
        )

        Text(text = page.description, modifier = Modifier.padding(horizontal = OnBoardingTextPadding),
            style = MaterialTheme.typography.bodyMedium,
            color = colorResource(id = R.color.description_onboarding_page)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OnBoardingPagePreview(){
    NewsAppTheme() {
        OnBoardingPage(page = pages[0])
    }
}