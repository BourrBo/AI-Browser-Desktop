// FUN_14000eac4 @ 14000eac4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

bool FUN_14000eac4(longlong param_1)

{
  char cVar1;
  ulonglong uVar2;
  LPVOID pvVar3;
  bool bVar4;
  undefined1 auStack_178 [32];
  int local_158 [4];
  longlong local_148 [18];
  undefined **local_b8 [12];
  LPVOID local_58;
  undefined8 uStack_50;
  undefined8 local_48;
  ulonglong uStack_40;
  longlong local_38 [4];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_178;
  FUN_14000ec28(local_38,param_1);
  local_58 = (LPVOID)0x0;
  uStack_50 = 0;
  local_48 = 0;
  uStack_40 = 0;
  uVar2 = FUN_14002d22c((undefined1 (*) [32])&DAT_1400560e0);
  FUN_140001934(&local_58,(undefined8 *)&DAT_1400560e0,uVar2);
  bVar4 = true;
  cVar1 = FUN_140024030(local_38,(short *)&local_58,1);
  if (7 < uStack_40) {
    pvVar3 = local_58;
    if ((0xfff < uStack_40 * 2 + 2) &&
       (pvVar3 = *(LPVOID *)((longlong)local_58 + -8),
       0x1f < (ulonglong)((longlong)local_58 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  if (cVar1 == '\0') {
    FUN_14000975c(local_148,local_38,1,1);
    local_158[0] = 0;
    FUN_140007e28(local_148,local_158);
    bVar4 = local_158[0] != 0;
    FUN_140009c74((longlong)local_b8);
    local_b8[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_b8);
  }
  FID_conflict__Tidy_deallocate(local_38);
  return bVar4;
}

