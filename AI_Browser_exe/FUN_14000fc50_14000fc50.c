// FUN_14000fc50 @ 14000fc50

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 *
FUN_14000fc50(undefined8 param_1,undefined8 *param_2,ulonglong *param_3,longlong param_4,
             short param_5,double param_6)

{
  ulonglong uVar1;
  double dVar2;
  uint uVar3;
  int iVar4;
  wchar_t *_Format;
  wchar_t ****ppppwVar5;
  longlong lVar6;
  ulonglong uVar7;
  undefined1 auStackY_e8 [32];
  uint local_a8 [4];
  ulonglong local_98;
  ulonglong uStack_90;
  wchar_t ***local_88;
  undefined8 uStack_80;
  ulonglong local_78;
  ulonglong local_70;
  undefined1 local_68 [8];
  ulonglong local_60;
  
  local_60 = DAT_140071348 ^ (ulonglong)auStackY_e8;
  uStack_80 = 0;
  local_78 = 0;
  local_70 = 0xf;
  local_88 = (wchar_t ***)0x0;
  uVar3 = *(uint *)(param_4 + 0x18) & 0x3000;
  if (uVar3 == 0x3000) {
    uVar7 = 0xffffffffffffffff;
    lVar6 = 0xd;
  }
  else {
    uVar7 = *(ulonglong *)(param_4 + 0x20);
    if ((longlong)uVar7 < 1) {
      if (uVar7 == 0) {
        if (uVar3 == 0) {
          lVar6 = 1;
          goto LAB_14000fd2e;
        }
        iVar4 = 0;
      }
      else {
        iVar4 = 6;
      }
    }
    else {
      iVar4 = (int)uVar7;
    }
    lVar6 = (longlong)iVar4;
    if ((uVar3 == 0x2000) &&
       (dVar2 = (double)FUN_14002d5f0((ulonglong)param_6), _DAT_1400562f0 < dVar2)) {
      FUN_14002ec94(param_6,(int *)local_a8);
      iVar4 = FUN_14002d5e8(local_a8[0]);
      lVar6 = lVar6 + (iVar4 * 0x7597) / 100000;
    }
  }
LAB_14000fd2e:
  uVar1 = lVar6 + 0x32;
  if (local_78 < uVar1) {
    std::basic_string<char,std::char_traits<char>,std::allocator<char>_>::append
              ((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)&local_88,
               uVar1 - local_78,'\0');
  }
  else {
    ppppwVar5 = &local_88;
    if (0xf < local_70) {
      ppppwVar5 = (wchar_t ****)local_88;
    }
    local_78 = uVar1;
    *(byte *)((longlong)ppppwVar5 + uVar1) = 0;
  }
  uVar1 = local_78;
  ppppwVar5 = &local_88;
  if (0xf < local_70) {
    ppppwVar5 = (wchar_t ****)local_88;
  }
  _Format = (wchar_t *)Ffmt(param_1,local_68,'\0',*(uint *)(param_4 + 0x18));
  iVar4 = FID_conflict__sprintf_p((wchar_t *)ppppwVar5,uVar1,_Format,uVar7 & 0xffffffff);
  local_98 = *param_3;
  uStack_90 = param_3[1];
  ppppwVar5 = &local_88;
  if (0xf < local_70) {
    ppppwVar5 = (wchar_t ****)local_88;
  }
  FUN_14000a9ac(param_1,param_2,&local_98,param_4,param_5,(byte *)ppppwVar5,(longlong)iVar4);
  if (0xf < local_70) {
    ppppwVar5 = (wchar_t ****)local_88;
    if ((0xfff < local_70 + 1) &&
       (ppppwVar5 = (wchar_t ****)local_88[-1],
       (byte *)0x1f < (byte *)((longlong)local_88 + (-8 - (longlong)ppppwVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppwVar5);
  }
  return param_2;
}

