// FUN_1400199ec @ 1400199ec

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_1400199ec(undefined8 *param_1,longlong param_2,undefined8 *param_3)

{
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar1;
  undefined8 uVar2;
  LPVOID pvVar3;
  undefined1 auStack_58 [32];
  LPVOID local_38 [3];
  ulonglong local_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  pbVar1 = FUN_1400077c4(param_2,(basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                                 local_38);
  uVar2 = FUN_14001e58c(param_1,(LPCSTR)pbVar1,'\x01');
  *param_3 = uVar2;
  if (0xf < local_20) {
    pvVar3 = local_38[0];
    if ((0xfff < local_20 + 1) &&
       (pvVar3 = *(LPVOID *)((longlong)local_38[0] + -8),
       0x1f < (ulonglong)((longlong)local_38[0] + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  return;
}

