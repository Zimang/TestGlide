package top.zimang.testglide.ui;

import android.os.Bundle;
import android.os.PersistableBundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import top.zimang.testglide.R;
import top.zimang.testglide.base.BaseFragment;

public class MainActivity extends AppCompatActivity {
    private FragmentManager fragmentManager;
    private BaseFragment targetFragment;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_layout);
    }

    @Override
    protected void onStart() {
        super.onStart();
        fragmentManager = getSupportFragmentManager();
        gotoFragment();
    }

    private void gotoFragment(){
        targetFragment=new GlideSplashFragment();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.setTransition(FragmentTransaction.TRANSIT_NONE);
        transaction.setTransition(FragmentTransaction.TRANSIT_NONE).replace(R.id.flContent, targetFragment);
        transaction.commit();
    }
}
