package sa.edu.iau.cshj.lab7.ui.components
import android.widget.RatingBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun StarRating(
    stars: Float,
    onStarsChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { context ->               // runs ONCE
            RatingBar(context).apply {
                numStars = 5
                stepSize = 0.5f
                // TODO 1: add a listener that calls onStarsChange(value)
               setOnRatingBarChangeListener {_, v, fromUser ->
                if (fromUser) onStarsChange(v)}
                //         ONLY when the USER changed the rating
            }
        },
        // TODO 2: update = ... copy stars into view.rating
        update = {view -> view.rating=stars},
        modifier = modifier
    )
}