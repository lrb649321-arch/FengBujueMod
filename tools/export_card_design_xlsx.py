import json
import os

import xlsxwriter


def main():
    base = os.path.join(os.getcwd(), "docs", "card_design")
    json_path = os.path.join(base, "feng_bujue_card_design_120.json")
    xlsx_path = os.path.join(base, "feng_bujue_card_design_120.xlsx")

    with open(json_path, "r", encoding="utf-8") as file:
        data = json.load(file)

    headers = data["headers"]
    rows = data["rows"]

    workbook = xlsxwriter.Workbook(xlsx_path)
    cards_sheet = workbook.add_worksheet("Cards")
    rules_sheet = workbook.add_worksheet("Rules")
    sources_sheet = workbook.add_worksheet("Sources")

    header_fmt = workbook.add_format(
        {
            "bold": True,
            "bg_color": "#2F243A",
            "font_color": "#FFFFFF",
            "border": 1,
            "align": "center",
            "valign": "vcenter",
        }
    )
    old_fmt = workbook.add_format(
        {"text_wrap": True, "valign": "top", "border": 1, "bg_color": "#F4F0FF"}
    )
    new_fmt = workbook.add_format(
        {"text_wrap": True, "valign": "top", "border": 1, "bg_color": "#EFFAF4"}
    )
    center_old_fmt = workbook.add_format(
        {
            "text_wrap": True,
            "valign": "top",
            "align": "center",
            "border": 1,
            "bg_color": "#F4F0FF",
        }
    )
    center_new_fmt = workbook.add_format(
        {
            "text_wrap": True,
            "valign": "top",
            "align": "center",
            "border": 1,
            "bg_color": "#EFFAF4",
        }
    )
    cell_fmt = workbook.add_format({"text_wrap": True, "valign": "top", "border": 1})

    for col, header in enumerate(headers):
        cards_sheet.write(0, col, header, header_fmt)

    center_headers = {
        "序号",
        "设计状态",
        "卡牌类型",
        "状态切换",
        "卡牌名称",
        "费用",
        "稀有度",
    }
    for row_index, row in enumerate(rows, 1):
        is_old = row["设计状态"] == "旧牌重做"
        for col, header in enumerate(headers):
            if header in center_headers:
                fmt = center_old_fmt if is_old else center_new_fmt
            else:
                fmt = old_fmt if is_old else new_fmt
            cards_sheet.write(row_index, col, row[header], fmt)

    for col, width in enumerate([6, 10, 10, 16, 16, 8, 10, 46, 28, 60]):
        cards_sheet.set_column(col, col, width)

    cards_sheet.set_row(0, 28)
    cards_sheet.freeze_panes(1, 0)
    cards_sheet.autofilter(0, 0, len(rows), len(headers) - 1)

    for sheet, sheet_rows in (
        (rules_sheet, data["rules"]),
        (sources_sheet, data["sources"]),
    ):
        for row_index, row in enumerate(sheet_rows):
            for col, value in enumerate(row):
                sheet.write(row_index, col, value, header_fmt if row_index == 0 else cell_fmt)
        sheet.freeze_panes(1, 0)

    rules_sheet.set_column(0, 0, 18)
    rules_sheet.set_column(1, 1, 100)
    sources_sheet.set_column(0, 0, 24)
    sources_sheet.set_column(1, 1, 78)
    sources_sheet.set_column(2, 2, 58)

    workbook.close()
    print(xlsx_path)
    print(len(rows))


if __name__ == "__main__":
    main()
