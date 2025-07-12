package com.example.tutionmanagementappication;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.AssignmentViewHolder> {

    private Context context;
    private List<AssignmentModel> assignmentList;

    public AssignmentAdapter(Context context, List<AssignmentModel> assignmentList) {
        this.context = context;
        this.assignmentList = assignmentList;
    }

    @Override
    public AssignmentViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.assignment_item, parent, false);
        return new AssignmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AssignmentViewHolder holder, int position) {
        AssignmentModel assignment = assignmentList.get(position);

        holder.title.setText(assignment.getTitle());
        holder.link.setText(assignment.getLink());

        // Make link clickable
        holder.link.setOnClickListener(v -> {
            String url = assignment.getLink();
            if (url != null && !url.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                context.startActivity(intent);
            }
        });

        // Subject color logic
        String title = assignment.getTitle().toLowerCase();
        int backgroundColor;

        if (title.contains("math")) {
            backgroundColor = Color.parseColor("#FF7043"); // Orange
        } else if (title.contains("english")) {
            backgroundColor = Color.parseColor("#42A5F5"); // Blue
        } else if (title.contains("history")) {
            backgroundColor = Color.parseColor("#66BB6A"); // Green
        } else {
            backgroundColor = Color.parseColor("#AB47BC"); // Default Purple
        }

        // Apply background color to the inner card container
        holder.cardContainer.setBackgroundColor(backgroundColor);

        // Icon stays white for contrast
        holder.iconBox.setBackgroundResource(R.drawable.circle_white_bg);
        holder.avatarIcon.setColorFilter(backgroundColor); // tint icon with same color

        // Text color readable
        holder.title.setTextColor(Color.BLACK);
        holder.link.setTextColor(Color.parseColor("#222222"));

        // Delete item
        holder.deleteBtn.setOnClickListener(v -> {
            assignmentList.remove(position);
            notifyItemRemoved(position);
        });
    }

    @Override
    public int getItemCount() {
        return assignmentList.size();
    }

    public static class AssignmentViewHolder extends RecyclerView.ViewHolder {
        TextView title, link;
        ImageView deleteBtn, avatarIcon;
        View iconBox, cardContainer;

        public AssignmentViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.assignmentTitle);
            link = itemView.findViewById(R.id.assignmentLink);
            deleteBtn = itemView.findViewById(R.id.deleteButton);
            iconBox = itemView.findViewById(R.id.iconBox);
            avatarIcon = itemView.findViewById(R.id.avatarIcon);
            cardContainer = itemView.findViewById(R.id.cardContainer);
        }
    }
}
