package com.bank.serviceImpl;

import com.bank.dto.EmailDetails;
import com.bank.entity.Transaction;
import com.bank.entity.User;
import com.bank.repository.TransactionRepository;
import com.bank.repository.UserRepository;
import com.bank.service.EmailService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@AllArgsConstructor
@Slf4j
public class BankStatement {
    @Autowired
    private TransactionRepository repository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EmailService emailService;
    private static final String FILE = "C:\\Users\\krati\\OneDrive\\Bank_statement_pdf\\MyStatement.pdf";

    /*
    * retrieves list of transactions within a data range given an account number
    * generate a pdf file of transactions
    * send the file via email
    * */
    public List<Transaction> generateStatement(String accountNUmber,String startDate, String endDate) throws FileNotFoundException, DocumentException {
        LocalDate start = LocalDate.parse(startDate, DateTimeFormatter.ISO_DATE);
        LocalDate end = LocalDate.parse(endDate,DateTimeFormatter.ISO_DATE);
        List<Transaction> transactionList = repository.findAll().stream().filter(transaction ->transaction.getAccountNumber().equals(accountNUmber))
                .filter(transaction -> transaction.getCreatedAt().isEqual(start)).filter(transaction -> transaction.getCreatedAt().isEqual(end)).toList();

        User user = userRepository.findByAccountNumber(accountNUmber);

        String customerName = user.getFirstName() + " " + user.getLastName();


//        Rectangle statementSize = new Rectangle(PageSize.A4);
//        Document document = new Document(statementSize);
//        log.info("setting size of document");
//        OutputStream outputStream = new FileOutputStream(FILE);
//        PdfWriter.getInstance(document, outputStream);
//        document.open();
//
//        PdfPTable bankInfoTable = new PdfPTable(1);
//        PdfPCell bankName = new PdfPCell(new Phrase("ABC Bank"));
//        bankName.setBorder(0);
//        bankName.setBackgroundColor(BaseColor.BLUE);
//        bankName.setPadding(20f);
//
//        PdfPCell bankAddress = new PdfPCell(new Phrase("70-sec,Jaipur, Rajasthan"));
//        bankAddress.setBorder(0);
//
//        bankInfoTable.addCell(bankName);
//        bankInfoTable.addCell(bankAddress);
//
//        PdfPTable statementInfo = new PdfPTable(2);
//        PdfPCell customerInfo = new PdfPCell(new Phrase("Start Date: "+startDate ));
//        //customerInfo.setBorder(0);
//        PdfPCell statement = new PdfPCell(new Phrase("STATEMENT OF ACCOUNT"));
//        statement.setBorder(0);
//        PdfPCell stopDate = new PdfPCell(new Phrase("End Date: "+endDate));
//        stopDate.setBorder(0);
//        PdfPCell name = new PdfPCell(new Phrase("Customer Name: "+customerName));
//        name.setBorder(0);
//        PdfPCell space = new PdfPCell();
//        PdfPCell address = new PdfPCell(new Phrase("Address: "+user.getAddress()));
//        address.setBorder(0);
//
//
//        PdfPTable transactionTable = new PdfPTable(4);
//        PdfPCell date = new PdfPCell(new Phrase("DATE"));
//        date.setBorder(0);
//        date.setBackgroundColor(BaseColor.BLUE);
//        PdfPCell transactionType = new PdfPCell(new Phrase("TRANSACTION TYPE"));
//        transactionType.setBorder(0);
//        transactionType.setBackgroundColor(BaseColor.BLUE);
//        PdfPCell transactionAmount = new PdfPCell(new Phrase("TRANSACTION AMOUNT"));
//        transactionAmount.setBorder(0);
//        transactionAmount.setBackgroundColor(BaseColor.BLUE);
//        PdfPCell status = new PdfPCell(new Phrase("STATUS"));
//        status.setBackgroundColor(BaseColor.BLUE);
//        status.setBorder(0);
//
//        transactionTable.addCell(date);
//        transactionTable.addCell(transactionType);
//        transactionTable.addCell(transactionAmount);
//        transactionTable.addCell(status);
//        transactionTable.addCell(space);
//        transactionTable.addCell(address);
//
//        transactionList.forEach(transaction -> {
//            transactionTable.addCell(new Phrase(transaction.getCreatedAt().toString()));
//            transactionTable.addCell(new Phrase(transaction.getTransactionType()));
//            transactionTable.addCell(new Phrase(transaction.getAmount().toString()));
//            transactionTable.addCell(new Phrase(transaction.getTransactionStatus()));
//        });
//
//        statementInfo.addCell(customerInfo);
//        statementInfo.addCell(statement);
//        statementInfo.addCell(endDate);
//        statementInfo.addCell(name);
//        statementInfo.addCell(space);
//        statementInfo.addCell(address);
//
//
//        document.add(bankInfoTable);
//        document.add(statementInfo);
//        document.add(transactionTable);
//
//        document.close();


        createPdf(transactionList, user, startDate, endDate, FILE);
        EmailDetails emailDetails = EmailDetails.builder()
                .recipient(user.getEmail())
                .subject("STATEMENT OF ACCOUNT")
                .message("Kindly find your requested  account statement attached!").attachment(FILE)
                .build();
        emailService.sendEmailWithAttachement(emailDetails);

        return transactionList;

    }
    // ================= PDF CREATION =================

    private void createPdf(
            List<Transaction> transactions,
            User user,
            String startDate,
            String endDate,
            String filePath) {

        try {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // ---------- FONTS ----------
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD, BaseColor.WHITE);
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
            Font normalFont = new Font(Font.FontFamily.HELVETICA, 10);

            // ---------- BANK HEADER ----------
            PdfPTable bankTable = new PdfPTable(1);
            bankTable.setWidthPercentage(100);

            PdfPCell bankName = new PdfPCell(new Phrase("ABC BANK", titleFont));
            bankName.setBackgroundColor(new BaseColor(0, 51, 102));
            bankName.setBorder(Rectangle.NO_BORDER);
            bankName.setPadding(15);
            bankName.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell bankAddress = new PdfPCell(
                    new Phrase("70-Sec, Jaipur, Rajasthan", normalFont));
            bankAddress.setBorder(Rectangle.NO_BORDER);
            bankAddress.setHorizontalAlignment(Element.ALIGN_CENTER);
            bankAddress.setPaddingBottom(10);

            bankTable.addCell(bankName);
            bankTable.addCell(bankAddress);
            bankTable.setSpacingAfter(20);

            document.add(bankTable);

            // ---------- CUSTOMER INFO ----------
            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(100);
            infoTable.setSpacingAfter(15);

            String customerName = user.getFirstName() + " " +
                    user.getLastName();

            infoTable.addCell(infoCell("Customer Name: " + customerName, normalFont));
            infoTable.addCell(infoCell("Account Number: " + user.getAccountNumber(), normalFont));
            infoTable.addCell(infoCell("Start Date: " + startDate, normalFont));
            infoTable.addCell(infoCell("End Date: " + endDate, normalFont));
            infoTable.addCell(infoCell("Address: " + user.getAddress(), normalFont, 2));

            document.add(infoTable);

            // ---------- TRANSACTION TABLE ----------
            PdfPTable transactionTable = new PdfPTable(4);
            transactionTable.setWidthPercentage(100);
            transactionTable.setWidths(new float[]{2, 3, 2, 2});
            transactionTable.setSpacingBefore(10);

            transactionTable.addCell(headerCell("DATE", headerFont));
            transactionTable.addCell(headerCell("TYPE", headerFont));
            transactionTable.addCell(headerCell("AMOUNT", headerFont));
            transactionTable.addCell(headerCell("STATUS", headerFont));

            BigDecimal totalCredit = BigDecimal.ZERO;
            BigDecimal totalDebit = BigDecimal.ZERO;

            for (Transaction tx : transactions) {
                transactionTable.addCell(dataCell(tx.getCreatedAt().toString(), normalFont));
                transactionTable.addCell(dataCell(tx.getTransactionType(), normalFont));
                transactionTable.addCell(dataCell(tx.getAmount().toString(), normalFont));
                transactionTable.addCell(dataCell(tx.getTransactionStatus(), normalFont));

                if ("CREDIT".equalsIgnoreCase(tx.getTransactionType())) {
                    totalCredit = totalCredit.add(tx.getAmount());
                } else {
                    totalDebit = totalDebit.add(tx.getAmount());
                }
            }

            document.add(transactionTable);

            // ---------- TOTALS ----------
            document.add(new Paragraph("\n"));
            document.add(new Paragraph("Total Credit: " + totalCredit, headerFont));
            document.add(new Paragraph("Total Debit: " + totalDebit, headerFont));

            // ---------- FOOTER ----------
            Paragraph footer = new Paragraph(
                    "\nThis is a system-generated statement. No signature required.",
                    normalFont);
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            log.info("Bank statement generated at {}", filePath);

        } catch (Exception e) {
            log.error("Error generating bank statement PDF", e);
        }
    }

    // ================= CELL HELPERS =================

    private PdfPCell infoCell(String text, Font font) {
        return infoCell(text, font, 1);
    }

    private PdfPCell infoCell(String text, Font font, int colspan) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(5);
        cell.setColspan(colspan);
        return cell;
    }

    private PdfPCell headerCell(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(6);
        return cell;
    }

    private PdfPCell dataCell(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(5);
        return cell;
    }
}
