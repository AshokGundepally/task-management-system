# Email Reminder Setup Guide

## 🎯 Feature Overview

Your Task Management System now includes **Email Reminder** functionality!

- Set reminder time when creating tasks
- Automatic email sent at reminder time
- Background scheduler checks every minute
- Email sent to user's registered email

---

## ⚙️ Email Configuration Setup

### Step 1: Choose Email Provider

**Recommended: Gmail** (easiest setup)

### Step 2: Get Gmail App Password

1. Go to your Google Account: https://myaccount.google.com/
2. Click **Security** (left sidebar)
3. Enable **2-Step Verification** (if not already enabled)
4. Search for **App passwords**
5. Click **App passwords**
6. Select:
   - App: **Mail**
   - Device: **Other** (enter "Task Management System")
7. Click **Generate**
8. Copy the 16-character password (e.g., `abcd efgh ijkl mnop`)

### Step 3: Update application.properties

Open: `src/main/resources/application.properties`

Replace these lines:
```properties
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

With your actual credentials:
```properties
spring.mail.username=yourname@gmail.com
spring.mail.password=abcdefghijklmnop
```

**Note:** Remove spaces from app password!

---

## 🚀 How to Use

### 1. Create Task with Reminder

**Frontend:**
1. Login to dashboard
2. Fill task form
3. Set **Reminder Time** (date + time)
4. Click "Create Task"

**Example:**
- Title: `Submit project`
- Description: `Final submission deadline`
- Status: `PENDING`
- Reminder Time: `2024-12-25 10:00 AM`

### 2. Email Will Be Sent

When reminder time arrives:
- Background scheduler detects it
- Email sent to your registered email
- Task marked as "reminder sent"

### 3. Email Content

```
Subject: Task Reminder: Submit project

Hello username,

This is a reminder for your task:

Title: Submit project
Description: Final submission deadline

Please complete this task at your earliest convenience.

Best regards,
Task Management System
```

---

## 🔧 Testing

### Quick Test (1 minute reminder):

1. **Create task** with reminder time = current time + 2 minutes
2. **Wait 2 minutes**
3. **Check your email**
4. You should receive reminder email!

### Example:
- Current time: 2:30 PM
- Set reminder: 2:32 PM
- Wait until 2:32 PM
- Email arrives!

---

## 📊 Database Changes

New columns added to `tasks` table:
- `reminder_time` (DATETIME) - When to send reminder
- `reminder_sent` (BOOLEAN) - Whether reminder was sent

**Backward Compatible:**
- Existing tasks work fine
- Both fields are optional (nullable)
- No data migration needed

---

## 🐛 Troubleshooting

### Email Not Sending?

**1. Check Email Credentials**
```properties
# Make sure these are correct
spring.mail.username=your-actual-email@gmail.com
spring.mail.password=your-16-char-app-password
```

**2. Check Console Logs**
Look for:
```
Sent 1 reminder(s) at 2024-12-25T10:00:00
```

**3. Check Gmail Settings**
- 2-Step Verification enabled?
- App password generated correctly?
- Less secure app access NOT needed (we use app password)

**4. Check Spam Folder**
- Email might be in spam
- Mark as "Not Spam"

### Reminder Not Triggering?

**1. Check Reminder Time**
- Must be in future when creating
- Format: `YYYY-MM-DDTHH:MM`

**2. Check Scheduler**
- Runs every 60 seconds
- Check console for scheduler activity

**3. Check Database**
```sql
SELECT * FROM tasks WHERE reminder_time IS NOT NULL;
```

---

## 🎨 Frontend Changes

### New Input Field
```html
<input type="datetime-local" id="reminderTime">
```

### Task Card Shows Reminder
```
⏰ Reminder: 12/25/2024, 10:00:00 AM
```

---

## 🔐 Security Notes

**App Password vs Regular Password:**
- ✅ Use App Password (16 characters)
- ❌ Don't use regular Gmail password
- ✅ App password is more secure
- ✅ Can be revoked anytime

**Email Privacy:**
- Emails sent only to task owner
- No one else receives your reminders
- Email content is task-specific

---

## 📝 Alternative Email Providers

### Using Outlook/Hotmail

```properties
spring.mail.host=smtp-mail.outlook.com
spring.mail.port=587
spring.mail.username=your-email@outlook.com
spring.mail.password=your-password
```

### Using Yahoo

```properties
spring.mail.host=smtp.mail.yahoo.com
spring.mail.port=587
spring.mail.username=your-email@yahoo.com
spring.mail.password=your-app-password
```

---

## ✅ Verification Checklist

- [ ] Email credentials added to application.properties
- [ ] Backend restarted after config change
- [ ] Created task with future reminder time
- [ ] Waited for reminder time to pass
- [ ] Received email successfully
- [ ] Task marked as reminder sent

---

## 🎯 Feature Summary

**What Was Added:**

**Backend (5 files):**
1. ✅ EmailService.java - Sends emails
2. ✅ ReminderScheduler.java - Background job
3. ✅ Task.java - Added reminderTime field
4. ✅ TaskRequest/Response - Added reminderTime
5. ✅ application.properties - Email config

**Frontend (3 files):**
1. ✅ dashboard.html - Reminder input field
2. ✅ app.js - Handle reminder time
3. ✅ style.css - Reminder display style

**Dependencies:**
1. ✅ spring-boot-starter-mail

---

## 🚀 Ready to Use!

1. **Setup email** (5 minutes)
2. **Restart backend**
3. **Create task with reminder**
4. **Receive email!**

---

**Enjoy your new Email Reminder feature!** 📧✨
