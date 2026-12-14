// FUN_140005d50 @ 140005d50

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 FUN_140005d50(longlong param_1,wchar_t param_2,char param_3)

{
  int iVar1;
  undefined4 extraout_var;
  undefined1 auStack_48 [32];
  mbstate_t local_28 [2];
  char local_20 [8];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_48;
  local_28[0] = 0;
  local_28[1] = 0;
  iVar1 = _Wcrtomb(local_20,param_2,local_28,(_Cvtvec *)(param_1 + 0x30));
  if (iVar1 != 1) {
    local_20[0] = param_3;
  }
  return CONCAT71((int7)(CONCAT44(extraout_var,iVar1) >> 8),local_20[0]);
}

