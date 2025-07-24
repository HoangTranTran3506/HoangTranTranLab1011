// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class N01313506Fragment extends Fragment {
    private RecyclerView recyclerView;
    private WebView webView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.n01313506_fragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.hoa_recyclerView_videos);
        webView = view.findViewById(R.id.hoa_webView_video);

        setupWebView();
        setupRecyclerView();
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void setupWebView() {
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());

        webView.setVisibility(View.GONE);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        List<VideoModal> videoList = getVideoList();
        VideoAdapter videoAdapter = new VideoAdapter(videoList, this::loadVideo);
        recyclerView.setAdapter(videoAdapter);
    }

    private void loadVideo(String videoUrl) {
        webView.setVisibility(View.VISIBLE);
        webView.loadUrl(videoUrl);
    }

    private List<VideoModal> getVideoList() {
        List<VideoModal> list = new ArrayList<>();
        String[] videoDescriptions = getResources().getStringArray(R.array.video_descriptions);
        String[] videoUrls = getResources().getStringArray(R.array.video_urls);

        for (int i = 0; i < videoDescriptions.length; i++) {
            list.add(new VideoModal(videoDescriptions[i], videoUrls[i]));
        }

        return list;
    }
}


