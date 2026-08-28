package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.HabeebyDatabase
import com.example.data.model.Address
import com.example.data.model.CatalogData
import com.example.data.repository.HabeebyRepository
import com.example.ui.viewmodel.HabeebyViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.UUID

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `read string from context matches app name`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Habeeby", appName)
    }

    @Test
    fun `catalog contains luxury UAE fragrance and fashion items`() {
        val products = CatalogData.products
        assertTrue(products.isNotEmpty())
        val fragrance = products.find { it.category == "fragrance" }
        assertNotNull(fragrance)
        assertTrue(fragrance!!.priceAed > 0)
    }

    @Test
    fun `promo code discounts applied correctly`() = runBlocking {
        val application = ApplicationProvider.getApplicationContext<android.app.Application>()
        val viewModel = HabeebyViewModel(application)

        viewModel.applyPromoCode("HABEEBY20")
        val promo = viewModel.appliedPromoCode.first()
        assertNotNull(promo)
        assertEquals("HABEEBY20", promo!!.code)
        assertEquals(20, promo.discountPercent)
        assertEquals(200.0, promo.minSpendAed, 0.01)
    }
}
