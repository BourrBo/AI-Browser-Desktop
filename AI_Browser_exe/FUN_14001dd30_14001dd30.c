// FUN_14001dd30 @ 14001dd30

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14001dd30(void)

{
  LPVOID pvVar1;
  LPCSTR pCVar2;
  ushort *puVar3;
  LPCWSTR lpCaption;
  LPVOID pvVar4;
  LPCWSTR ***ppppWVar5;
  undefined8 ****ppppuVar6;
  undefined1 auStack_1a8 [32];
  undefined4 local_188;
  longlong local_178;
  undefined1 local_170 [128];
  undefined **local_f0 [12];
  undefined8 *local_90;
  ulonglong local_88;
  LPCWSTR **local_70;
  undefined8 uStack_68;
  undefined8 local_60;
  ulonglong uStack_58;
  undefined8 ***local_50 [2];
  ulonglong local_40;
  ulonglong local_38;
  undefined1 local_30;
  undefined7 uStack_2f;
  undefined8 local_20;
  ulonglong uStack_18;
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_1a8;
  local_188 = 0;
  pCVar2 = (LPCSTR)FUN_140023b44((undefined8 *)&local_30);
  FUN_140002e14(&local_178,1);
  FUN_140024a4c((LPWSTR)local_50,pCVar2);
  ppppuVar6 = local_50;
  if (7 < local_38) {
    ppppuVar6 = (undefined8 ****)local_50[0];
  }
  FUN_14000230c(&local_178,ppppuVar6,local_40);
  FID_conflict__Tidy_deallocate((longlong *)local_50);
  uStack_68 = 0;
  local_60 = _DAT_140055c10;
  uStack_58 = _UNK_140055c18;
  local_70 = (LPCWSTR **)0x0;
  local_188 = 9;
  FUN_1400045c0((longlong)local_170,(longlong *)&local_90);
  if (local_90 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_70,local_90,local_88);
  }
  FUN_140003a14((longlong)local_f0);
  local_f0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_f0);
  if (0xf < uStack_18) {
    pvVar1 = (LPVOID)CONCAT71(uStack_2f,local_30);
    pvVar4 = pvVar1;
    if ((0xfff < uStack_18 + 1) &&
       (pvVar4 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  local_20 = _DAT_140056300;
  uStack_18 = _UNK_140056308;
  local_30 = 0;
  puVar3 = (ushort *)FUN_140023378(&local_90);
  lpCaption = (LPCWSTR)FUN_140018ac4(local_50,puVar3);
  if (7 < *(ulonglong *)(lpCaption + 0xc)) {
    lpCaption = *(LPCWSTR *)lpCaption;
  }
  ppppWVar5 = &local_70;
  if (7 < uStack_58) {
    ppppWVar5 = (LPCWSTR ***)local_70;
  }
  MessageBoxW((HWND)0x0,(LPCWSTR)ppppWVar5,lpCaption,0x10);
  FID_conflict__Tidy_deallocate((longlong *)local_50);
  FID_conflict__Tidy_deallocate((longlong *)&local_90);
  if (7 < uStack_58) {
    ppppWVar5 = (LPCWSTR ***)local_70;
    if ((0xfff < uStack_58 * 2 + 2) &&
       (ppppWVar5 = (LPCWSTR ***)local_70[-1],
       0x1f < (ulonglong)((longlong)local_70 + (-8 - (longlong)ppppWVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppWVar5);
  }
  return;
}

