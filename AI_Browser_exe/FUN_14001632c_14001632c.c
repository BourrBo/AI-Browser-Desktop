// FUN_14001632c @ 14001632c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001632c(undefined8 *param_1,longlong *param_2)

{
  char *_Str;
  size_t sVar1;
  undefined1 (*pauVar2) [32];
  undefined *puVar3;
  LPVOID pvVar4;
  undefined1 (*pauVar5) [32];
  undefined1 auStackY_b8 [32];
  LPVOID local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  ulonglong uStack_68;
  undefined1 (*local_60 [3]) [32];
  ulonglong local_48;
  longlong local_40 [4];
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStackY_b8;
  _Str = (char *)param_1[1];
  local_80 = (LPVOID)0x0;
  uStack_78 = 0;
  local_70 = 0;
  uStack_68 = 0;
  sVar1 = strlen(_Str);
  FUN_140001854(&local_80,(undefined8 *)_Str,sVar1);
  FUN_140024a4c((LPWSTR)local_60,(LPCSTR)&local_80);
  pauVar2 = (undefined1 (*) [32])FUN_140015710(local_40,param_1);
  pauVar5 = (undefined1 (*) [32])local_60;
  if (7 < local_48) {
    pauVar5 = local_60[0];
  }
  if (7 < *(ulonglong *)(*pauVar2 + 0x18)) {
    pauVar2 = *(undefined1 (**) [32])*pauVar2;
  }
  puVar3 = FUN_14001c8bc();
  FUN_14001c938((longlong)puVar3,3,pauVar2,*(undefined4 *)(param_1 + 2),pauVar5,param_2);
  FID_conflict__Tidy_deallocate(local_40);
  FID_conflict__Tidy_deallocate((longlong *)local_60);
  if (0xf < uStack_68) {
    pvVar4 = local_80;
    if ((0xfff < uStack_68 + 1) &&
       (pvVar4 = *(LPVOID *)((longlong)local_80 + -8),
       0x1f < (ulonglong)((longlong)local_80 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  return;
}

