// FUN_14004b684 @ 14004b684

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14004b684(longlong param_1)

{
  int iVar1;
  ulong uVar2;
  longlong lVar3;
  undefined1 auStackY_f8 [32];
  wchar_t local_c8 [88];
  ulonglong local_18;
  longlong lVar4;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_f8;
  *(uint *)(param_1 + 0x10) = *(uint *)(param_1 + 0x10) | 0x104;
  iVar1 = FUN_140041bc0(local_c8,0x55);
  if (1 < iVar1) {
    lVar3 = -1;
    do {
      lVar4 = lVar3;
      lVar3 = lVar4 + 1;
    } while (local_c8[lVar3] != L'\0');
    uVar2 = FUN_140049c3c((short *)(param_1 + 600),0x55,(longlong)local_c8,lVar4 + 2);
    if (uVar2 != 0) {
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
  }
  return;
}

