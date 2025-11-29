package top.zimang.testglide.ui;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import top.zimang.testglide.R;
import top.zimang.testglide.adapter.FairyPicAdapter;
import top.zimang.testglide.base.BaseFragment;
import top.zimang.testglide.bean.Fairy;
import top.zimang.testglide.constants.Constants;
import top.zimang.testglide.ui.view.SpaceItemDecoration;

public class GlideSplashFragment extends BaseFragment {
    public MyHandler mHandler;

    public void updateFairyList() {
        listAdapter.updateFairyList(Fairy.getRandonFairyList());
    }

    FairyPicAdapter listAdapter;
    RecyclerView recyclerView;

    @Override
    public int getLayoutResID() {
        return R.layout.glide_splash_main_layout;
    }

    @Override
    public void initView(View view) {
        listAdapter = new FairyPicAdapter(getContext());
        recyclerView = view.findViewById(R.id.fairy_pic_list);
        GridLayoutManager mGridLayoutManager = new GridLayoutManager(getContext(), 2);
        recyclerView.setLayoutManager(mGridLayoutManager);
        recyclerView.addItemDecoration(new SpaceItemDecoration(getResources().getInteger(R.integer.radio_item_star)));
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(listAdapter);

        recyclerView.setOverScrollMode(View.OVER_SCROLL_NEVER);
    }

    @Override
    public void initData() {
        mHandler = new MyHandler(this);
        mHandler.sendEmptyMessage(Constants.MSG_UPDATE_CURRENT_FAIRY_LIST);
    }

    @Override
    public void initViewListener() {

    }

    private static class MyHandler extends Handler {
        WeakReference<GlideSplashFragment> weakReference;

        MyHandler(GlideSplashFragment glideSplashFragment) {
            weakReference = new WeakReference<>(glideSplashFragment);
        }

        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            final GlideSplashFragment glideSplashFragment = weakReference.get();
            if (glideSplashFragment == null) {
                return;
            }
            // 只有界面显示了，才进行接收数据
            Lifecycle lifecycle = glideSplashFragment.getLifecycle();
            Log.d(glideSplashFragment.TAG, "handleMessage: lifecycle = " + lifecycle);
            if (null != lifecycle) {
                Lifecycle.State currentState = lifecycle.getCurrentState();
                Log.d(glideSplashFragment.TAG, "handleMessage: currentState = " + currentState);
                if (Lifecycle.State.RESUMED != currentState) {
                    return;
                }
            }
//            Log.d(glideSplashFragment.TAG, "handleMessage: " + msg.what);
            switch (msg.what) {
                case Constants.MSG_UPDATE_CURRENT_FAIRY_LIST:
                    Log.d(glideSplashFragment.TAG, "MSG_UPDATE_CURRENT_FAIRY_LIST");
                    weakReference.get().updateFairyList();
                    Message message = new Message();
                    message.what = Constants.MSG_UPDATE_CURRENT_FAIRY_LIST;
                    sendMessageDelayed(message, Constants.INTER_TIME * 1000);
                    break;
//                case RadioConstants.MSG_UPDATE_RADIO_PLAY_STATUS:
//                    glideSplashFragment.updatePlayAnim();
//                    break;
//                case RadioConstants.MSG_UPDATE_RADIO_FM_LIST:
//                    removeMessages(RadioConstants.MSG_SCAN_TIMEOUT);
//                    glideSplashFragment.updateFMListFragment();
//                    break;
//                case RadioConstants.MSG_UPDATE_RADIO_COLLECT_LIST:
//                    glideSplashFragment.updateCollectListFragment();
//                    break;
//                case RadioConstants.MSG_UPDATE_RADIO_AM_LIST:
//                    removeMessages(RadioConstants.MSG_SCAN_TIMEOUT);
//                    glideSplashFragment.updateAMListFragment();
//                    break;
//                case RadioConstants.MSG_UPDATE_RADIO_SEARCH_STATUS:
//                    glideSplashFragment.updateSearchingView((Boolean) msg.obj);
//                    break;
//                //搜索倒计时
//                case RadioConstants.MSG_SCAN_TIMEOUT:
//                    glideSplashFragment.updateViewWithScanTimeOut();
//                    break;
                default:
                    break;
            }
        }
    }
}
