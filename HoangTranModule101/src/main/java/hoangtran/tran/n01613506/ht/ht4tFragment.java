// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class ht4tFragment extends Fragment {
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.ht4t_fragment, container, false);

        View imageView = rootView.findViewById(R.id.hoa_imageView);

        return rootView;
    }
}