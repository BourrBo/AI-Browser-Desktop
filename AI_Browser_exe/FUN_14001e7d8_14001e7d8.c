// FUN_14001e7d8 @ 14001e7d8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

HMODULE FUN_14001e7d8(HMODULE param_1,longlong param_2,LPCWSTR param_3,DWORD param_4,char *param_5)

{
  LPVOID pvVar1;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar2;
  LPVOID pvVar3;
  undefined1 auStackY_b8 [32];
  HMODULE local_88;
  undefined1 local_80;
  undefined8 local_78;
  undefined8 local_68;
  ulonglong uStack_60;
  LPVOID local_58 [3];
  ulonglong local_40;
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_b8;
  local_88 = param_1;
  pbVar2 = FUN_1400077c4(param_2,(basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                                 local_58);
  local_88 = FUN_14001ed74((HMODULE)&local_78,(byte *)pbVar2,param_5,param_3,param_4);
  if (0xf < *(ulonglong *)(local_88 + 6)) {
    local_88 = *(HMODULE *)local_88;
  }
  *(undefined ***)param_1 = std::exception::vftable;
  *(longlong *)(param_1 + 2) = 0;
  *(undefined8 *)(param_1 + 4) = 0;
  local_80 = 1;
  __std_exception_copy((longlong *)&local_88,(longlong *)(param_1 + 2));
  *(undefined ***)param_1 = std::runtime_error::vftable;
  if (0xf < uStack_60) {
    pvVar1 = (LPVOID)CONCAT71(local_78._1_7_,(undefined1)local_78);
    pvVar3 = pvVar1;
    if ((0xfff < uStack_60 + 1) &&
       (pvVar3 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  local_68 = _DAT_140056300;
  uStack_60 = _UNK_140056308;
  local_78._0_1_ = 0;
  if (0xf < local_40) {
    pvVar3 = local_58[0];
    if ((0xfff < local_40 + 1) &&
       (pvVar3 = *(LPVOID *)((longlong)local_58[0] + -8),
       0x1f < (ulonglong)((longlong)local_58[0] + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  *(undefined ***)param_1 = SysError::vftable;
  return param_1;
}

