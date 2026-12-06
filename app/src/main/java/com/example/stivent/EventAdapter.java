
package com.example.stivent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private ArrayList<Event> eventList;

    public EventAdapter(ArrayList<Event> eventList) {
        this.eventList = new ArrayList<>(eventList);
    }

    public void updateList(ArrayList<Event> newList) {
        eventList.clear();
        eventList.addAll(newList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);

        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {

        Event event = eventList.get(position);

        // Display event preview information
        holder.txtEventName.setText(event.getEventName());
        holder.txtEventCategory.setText(event.getEventCategory());
        holder.txtEventDate.setText(event.getEventDate());
        holder.txtEventLocation.setText(event.getEventLocation());
        holder.txtEventTime.setText(event.getEventTime());

        // Display button text instead of the full description
        holder.txtEventDetails.setText("View Event Details →");

        // Open full details ONLY when View Event Details is clicked
        holder.txtEventDetails.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    EventDetailsActivity.class
            );

            intent.putExtra("eventName", event.getEventName());
            intent.putExtra("eventCategory", event.getEventCategory());
            intent.putExtra("eventDate", event.getEventDate());
            intent.putExtra("eventLocation", event.getEventLocation());
            intent.putExtra("eventTime", event.getEventTime());
            intent.putExtra("eventDetails", event.getEventDetails());

            v.getContext().startActivity(intent);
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
        TextView txtEventLocation;
        TextView txtEventTime;
        TextView txtEventDetails;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);

            txtEventName = itemView.findViewById(R.id.txtEventName);
            txtEventCategory = itemView.findViewById(R.id.txtEventCategory);
            txtEventDate = itemView.findViewById(R.id.txtEventDate);
            txtEventLocation = itemView.findViewById(R.id.txtEventLocation);
            txtEventTime = itemView.findViewById(R.id.txtEventTime);
            txtEventDetails = itemView.findViewById(R.id.txtEventDetails);
        }
    }
}

