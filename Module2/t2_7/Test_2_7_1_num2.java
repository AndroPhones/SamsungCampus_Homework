public void onActivityResult(int requestCode, int resultCode, Intent data) {
    String login = data.getStringExtra("LOGIN");
    String password = data.getStringExtra("PASSWORD");
    Toast.makeText(MainActivity.this, login + ":" + password, Toast.LENGTH_SHORT).show();
}
