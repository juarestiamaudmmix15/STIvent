package com.example.stivent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdminEventAdapter extends RecyclerView.Adapter<AdminEventAdapter.EventViewHolder> {

    public interface OnEventActionListener {
        void onEdit(Event event);
        void onDelete(Event event);
    }

    private ArrayList<Event> eventList;
    private OnEventActionListener listener;

    public AdminEventAdapter(
            ArrayList<Event> eventList,
            OnEventActionListener listener
    ) {
        this.eventList = eventList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_admin_event, parent, false);

        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull EventViewHolder holder,
            int position
    ) {
        Event event = eventList.get(position);

        holder.txtEventName.setText(event.getEventName());
        holder.txtEventCategory.setText(event.getEventCategory());
        holder.txtEventDate.setText(event.getEventDate());

        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(event);
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(event);
            }
        });
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public static class EventViewHolder extends RecyclerView.ViewHolder {

        TextView txtEventName;
        TextView txtEventCategory;
        TextView txtEventDate;
        Button btnEdit;
        Button btnDelete;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);

            txtEventName = itemView.findViewById(R.id.txtAdminEventName);
            txtEventCategory = itemView.findViewById(R.id.txtAdminEventCategory);
            txtEventDate = itemView.findViewById(R.id.txtAdminEventDate);
            btnEdit = itemView.findViewById(R.id.btnEditEvent);
            btnDelete = itemView.findViewById(R.id.btnDeleteEvent);
        }
    }
}
