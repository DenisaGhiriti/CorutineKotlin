import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import ro.cunbm.corutine.R // Asigurați-vă că pachetul este corect

class ImageAdapter(private val imageUris: List<String>) :
    RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imageViewDigit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image, parent, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val imageUrl = imageUris[position]

        // Adăugăm logare pentru a vedea ce încearcă să încarce
        Log.d("Coil_Debug", "Attempting to load URL: $imageUrl")

        holder.imageView.load(imageUrl) {
            crossfade(true)
            placeholder(R.drawable.ic_launcher_background)
            error(R.drawable.ic_launcher_background)

            // Adăugăm un listener pentru a prinde erorile (Network, Decoding, etc.)
            listener(
                onStart = { Log.d("Coil_Debug", "Load started for $imageUrl") },
                onError = { request, result ->
                    Log.e("Coil_Debug", "Load FAILED for $imageUrl. Error: ${result.throwable}")
                },
                onSuccess = { request, result ->
                    Log.d("Coil_Debug", "Load SUCCESS for $imageUrl")
                }
            )
        }
    }

    override fun getItemCount() = imageUris.size
}