// FUN_14004bb74 @ 14004bb74

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

uint FUN_14004bb74(ushort *param_1)

{
  int iVar1;
  uint uVar2;
  ulong uVar3;
  __acrt_ptd *p_Var4;
  longlong lVar5;
  undefined1 auStackY_138 [32];
  WCHAR local_108 [120];
  ulonglong local_18;
  longlong lVar6;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_138;
  p_Var4 = FUN_140040054();
  iVar1 = FUN_140041b30(param_1,(-(uint)(*(int *)(p_Var4 + 0xb0) != 0) & 0xfffff002) + 0x1001,
                        local_108,0x78);
  if (iVar1 == 0) {
    *(undefined4 *)(p_Var4 + 0xa8) = 0;
    uVar2 = 1;
  }
  else {
    iVar1 = _wcsicmp(*(wchar_t **)(p_Var4 + 0x98),local_108);
    if (iVar1 == 0) {
      lVar5 = -1;
      do {
        lVar6 = lVar5;
        lVar5 = lVar6 + 1;
      } while (param_1[lVar5] != 0);
      uVar3 = FUN_140049c3c((short *)(p_Var4 + 0x2f0),0x55,(longlong)param_1,lVar6 + 2);
      if (uVar3 != 0) {
                    /* WARNING: Subroutine does not return */
        _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      *(uint *)(p_Var4 + 0xa8) = *(uint *)(p_Var4 + 0xa8) | 4;
    }
    uVar2 = ~(*(uint *)(p_Var4 + 0xa8) >> 2) & 1;
  }
  return uVar2;
}

