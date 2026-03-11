package com.example.petkommobilapp.LISTVIEW;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.LISTVIEW.ItemAdapter;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.PluRepository;

import java.util.ArrayList;
import java.util.List;

public class ListFragment extends Fragment {

    public static ArrayList<Pair<Long, PCTUS_URUN>> mItemArray;
    private static DragListView mDragListView;
    private ListSwipeHelper mSwipeHelper;
    static PluRepository pluRepo;

    private static Activity activity;

    public static int plu_no;

    public static ListFragment newInstance() {
        return new ListFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setHasOptionsMenu(true);
        } catch (Exception ex) {
            Toast.makeText(getActivity(), ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.list_layout, container, false);
        mDragListView = (DragListView) view.findViewById(R.id.drag_list_view);
        mDragListView.getRecyclerView().setVerticalScrollBarEnabled(true);

        activity = getActivity();
        pluRepo = new PluRepository();


        mItemArray = new ArrayList<>();



     /*   mItemArray.add(new Pair<>((long) 1, pp));
        mItemArray.add(new Pair<>((long) 21, pp1));
        mItemArray.add(new Pair<>((long) 31, pp2));
        mItemArray.add(new Pair<>((long) 43, pp3));*/


      /*  mItemArray = new ArrayList<>();
        for (int i = 0; i < 40; i++) {
            mItemArray.add(new Pair<Long, PCTUS_URUN>((long) i, "Item " + i));
        }*/


        //setupGridHorizontalRecyclerView();
        //setupListRecyclerView();
        //setupGridVerticalRecyclerView();

        LoadData();
        return view;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ((AppCompatActivity) getActivity()).getSupportActionBar().setTitle("List and Grid");
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.menu_list, menu);
    }

    @Override
    public void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        menu.findItem(R.id.action_disable_drag).setVisible(mDragListView.isDragEnabled());
        menu.findItem(R.id.action_enable_drag).setVisible(!mDragListView.isDragEnabled());
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.action_disable_drag) {
            mDragListView.setDragEnabled(true);
            getActivity().supportInvalidateOptionsMenu();
            return true;
        }else if (itemId == R.id.action_enable_drag){
            mDragListView.setDragEnabled(true);
            getActivity().supportInvalidateOptionsMenu();
            return true;
        }else if (itemId == R.id.action_list){
            setupListRecyclerView();
            return true;
        }else if (itemId == R.id.action_grid_vertical){
            setupGridVerticalRecyclerView();
            return true;
        }else if (itemId ==R.id.action_grid_horizontal){
            setupGridHorizontalRecyclerView();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void setupListRecyclerView() {
        mDragListView.setLayoutManager(new LinearLayoutManager(getContext()));
        ItemAdapter listAdapter = new ItemAdapter(mItemArray, R.layout.list_item, R.id.item_layout, false);
        mDragListView.setAdapter(listAdapter, true);
        mDragListView.setCanDragHorizontally(true);
        mDragListView.setCanDragVertically(true);
        mDragListView.setCustomDragItem(new MyDragItem(getContext(), R.layout.list_item));
        mDragListView.setCustomDragItem(null);
    }

    private static void setupGridVerticalRecyclerView() {
        mDragListView.setLayoutManager(new GridLayoutManager(newInstance().getActivity(), 1));
        ItemAdapter listAdapter = new ItemAdapter(mItemArray, R.layout.list_item, R.id.item_layout, true);
        mDragListView.setAdapter(listAdapter, true);
        mDragListView.setCanDragHorizontally(true);
        mDragListView.setCanDragVertically(true);
        mDragListView.setCustomDragItem(null);

    }

    private void setupGridHorizontalRecyclerView() {
        mDragListView.setLayoutManager(new GridLayoutManager(getContext(), 4, LinearLayoutManager.HORIZONTAL, false));
        ItemAdapter listAdapter = new ItemAdapter(mItemArray, R.layout.grid_item, R.id.item_layout, true);
        mDragListView.setAdapter(listAdapter, true);
        mDragListView.setCanDragHorizontally(true);
        mDragListView.setCanDragVertically(true);
        mDragListView.setCustomDragItem(null);
    }

    private void LoadData() {
        //ProgressDialog loading = Loading();
        //loading.show();
        mItemArray = new ArrayList<>();
        AsyncTask<Void, Void, Void> task = new AsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackground(Void... voids) {
                List<PCTUS_URUN> _uruns = pluRepo.getPluUrunList(plu_no);

                for (PCTUS_URUN cc :
                        _uruns) {
                    cc.setPctus_stokcinsi(cc.getPctus_stokcinsi().trim());
                    mItemArray.add(new Pair<>((long) cc.getPctus_tus_sira2(), cc));
                }

                return null;
            }

            @Override
            protected void onPostExecute(Void unused) {
                //loading.hide();
                setupGridVerticalRecyclerView();
                mDragListView.notify();
                super.onPostExecute(unused);
            }
        };

        task.execute((Void[]) null);
    }

    public static void LoadDataV2() {
        ProgressDialog loading = LoadingV2();
        loading.show();
        mItemArray = new ArrayList<>();
        AsyncTask<Void, Void, Void> task = new AsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackground(Void... voids) {
                List<PCTUS_URUN> _uruns = pluRepo.getPluUrunList(plu_no);

                for (PCTUS_URUN cc :
                        _uruns) {
                    cc.setPctus_stokcinsi(cc.getPctus_stokcinsi().trim());
                    mItemArray.add(new Pair<>((long) cc.getPctus_tus_sira2(), cc));
                }

                return null;
            }

            @Override
            protected void onPostExecute(Void unused) {
                loading.hide();
                setupGridVerticalRecyclerView();
                mDragListView.notify();
                super.onPostExecute(unused);
            }
        };

        task.execute((Void[]) null);
    }

    private static class MyDragItem extends DragItem {

        MyDragItem(Context context, int layoutId) {
            super(context, layoutId);
        }

        @Override
        public void onBindDragView(View clickedView, View dragView) {
            CharSequence text = ((TextView) clickedView.findViewById(R.id.text)).getText();
            ((TextView) dragView.findViewById(R.id.text)).setText(text);
            dragView.findViewById(R.id.item_layout).setBackgroundColor(dragView.getResources().getColor(R.color.list_item_background));
        }
    }

    private ProgressDialog Loading() {
        ProgressDialog progress = new ProgressDialog(getActivity());
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }

    private static ProgressDialog LoadingV2() {
        ProgressDialog progress = new ProgressDialog(activity);
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }
}

