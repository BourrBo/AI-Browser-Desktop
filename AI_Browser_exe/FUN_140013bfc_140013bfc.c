// FUN_140013bfc @ 140013bfc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_140013bfc(longlong *param_1,longlong param_2)

{
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar1;
  LPVOID pvVar2;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar3;
  undefined1 auStack_58 [32];
  LPVOID local_38 [3];
  ulonglong local_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  pbVar1 = FUN_1400077c4(param_2,(basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                                 local_38);
  pbVar3 = pbVar1;
  if (0xf < *(ulonglong *)(pbVar1 + 0x18)) {
    pbVar3 = *(basic_string<char,std::char_traits<char>,std::allocator<char>_> **)pbVar1;
  }
  FUN_14001309c(param_1,pbVar3,*(ulonglong *)(pbVar1 + 0x10));
  if (0xf < local_20) {
    pvVar2 = local_38[0];
    if ((0xfff < local_20 + 1) &&
       (pvVar2 = *(LPVOID *)((longlong)local_38[0] + -8),
       0x1f < (ulonglong)((longlong)local_38[0] + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  return param_1;
}

