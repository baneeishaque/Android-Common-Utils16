package ndk.utils_android16.widgets.pass_book;

import org.json.JSONObject;

public interface RowDetailProvider {

    String getRowDetail(JSONObject transactionRow);
}
