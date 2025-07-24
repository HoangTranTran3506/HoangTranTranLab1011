// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

public class HTNJFragment extends Fragment {
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.htnj_fragment, container, false);

        View imageView = rootView.findViewById(R.id.hoa_imageView);

        return rootView;
    }
}
