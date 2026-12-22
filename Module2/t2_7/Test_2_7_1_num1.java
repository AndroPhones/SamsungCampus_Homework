View.OnClickListener listener = new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent i;
        i = new Intent(FirstActivity.this, SecondActivity.class);
        startActivity(i);
    }
};
