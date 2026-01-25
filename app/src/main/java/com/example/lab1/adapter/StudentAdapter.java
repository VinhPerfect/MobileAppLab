package com.example.lab1.adapter;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<Student> list;

    public StudentAdapter(List<Student> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student s = list.get(position);
        holder.txtName.setText(s.getName());
        holder.txtEmail.setText(s.getEmail());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtEmail;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtEmail = itemView.findViewById(R.id.txtEmail);
        }
    }
}

