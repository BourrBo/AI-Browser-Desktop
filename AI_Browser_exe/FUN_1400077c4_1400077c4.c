// FUN_1400077c4 @ 1400077c4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

basic_string<char,std::char_traits<char>,std::allocator<char>_> *
FUN_1400077c4(longlong param_1,
             basic_string<char,std::char_traits<char>,std::allocator<char>_> *param_2)

{
  LPVOID pvVar1;
  undefined1 auStack_78 [32];
  undefined4 local_58;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *local_50;
  undefined8 *local_48;
  ulonglong local_40;
  LPVOID local_30;
  undefined8 uStack_28;
  undefined8 local_20;
  ulonglong uStack_18;
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_78;
  uStack_28 = 0;
  local_20 = _DAT_140055c10;
  uStack_18 = _UNK_140055c18;
  local_30 = (LPVOID)0x0;
  local_58 = 4;
  local_50 = param_2;
  FUN_1400045c0(param_1 + 8,(longlong *)&local_48);
  if (local_48 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_30,local_48,local_40);
  }
  FUN_140024a6c(param_2,(LPCWSTR)&local_30);
  if (7 < uStack_18) {
    pvVar1 = local_30;
    if ((0xfff < uStack_18 * 2 + 2) &&
       (pvVar1 = *(LPVOID *)((longlong)local_30 + -8),
       0x1f < (ulonglong)((longlong)local_30 + (-8 - (longlong)pvVar1)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar1);
  }
  return param_2;
}

