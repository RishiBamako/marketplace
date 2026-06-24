package com.rishi.marketplace.presentation.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.rishi.marketplace.domain.model.Product

@Composable
fun ProductCard(
    product: Product?,
    modifier: Modifier = Modifier,
    onCheckout: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        if (product == null) {
            // Shimmer placeholder – the shimmer effect is applied externally
            Column(modifier = Modifier.padding(16.dp)) {
                Spacer(modifier = Modifier.height(100.dp).fillMaxWidth()) // placeholder for image
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Loading...")
            }
        } else {
            Row(modifier = Modifier.padding(16.dp)) {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.title,
                    modifier = Modifier.size(80.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = product.title, style = MaterialTheme.typography.titleMedium)
                    Text(text = "Price: $${product.retailPrice}", style = MaterialTheme.typography.bodyLarge)
                    Text(text = "Inventory: ${product.inventoryCount}", style = MaterialTheme.typography.bodySmall)
                    Text(text = "Category: ${product.category}", style = MaterialTheme.typography.labelSmall)
                    Button(onClick = onCheckout, modifier = Modifier.padding(top = 8.dp)) {
                        Text("Checkout")
                    }
                }
            }
        }
    }
}