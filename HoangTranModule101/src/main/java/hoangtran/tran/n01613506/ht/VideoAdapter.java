// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {
private final List<VideoModal> videoList;
private final OnVideoClickListener listener;

public interface OnVideoClickListener {
    void onVideoClick(String videoId);
}

public VideoAdapter(List<VideoModal> videoList, OnVideoClickListener listener) {
    this.videoList = videoList;
    this.listener = listener;
}

@NonNull
@Override
public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_video, parent, false);
    return new VideoViewHolder(view);
}

@Override
public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
    VideoModal videoItem = videoList.get(position);
    holder.textViewTitle.setText(videoItem.getTitle());
    holder.itemView.setOnClickListener(v -> listener.onVideoClick(videoItem.getVideoId()));
}

@Override
public int getItemCount() {
    return videoList.size();
}

public static class VideoViewHolder extends RecyclerView.ViewHolder {
    TextView textViewTitle;
    ImageView playButton;

    public VideoViewHolder(@NonNull View itemView) {
        super(itemView);
        textViewTitle = itemView.findViewById(R.id.hoa_textViewTitle);
        playButton = itemView.findViewById(R.id.hoa_imageViewPlay);
    }
}
}
