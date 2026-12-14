// FUN_14004bd1c @ 14004bd1c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

bool FUN_14004bd1c(wchar_t *param_1)

{
  int iVar1;
  bool bVar2;
  undefined1 auStack_48 [32];
  WCHAR local_28 [12];
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_48;
  iVar1 = FUN_140041b30((ushort *)param_1,0x59,local_28,9);
  if (iVar1 == 0) {
    bVar2 = false;
  }
  else {
    iVar1 = wcsncmp(local_28,param_1,9);
    bVar2 = iVar1 == 0;
  }
  return bVar2;
}

