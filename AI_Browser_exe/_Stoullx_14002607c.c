// _Stoullx @ 14002607c

/* Library Function - Single Match
    _Stoullx
   
   Library: Visual Studio 2019 Release */

ulonglong _Stoullx(byte *param_1,undefined8 *param_2,uint param_3,undefined4 *param_4)

{
  byte bVar1;
  int iVar2;
  char *pcVar3;
  ulong *puVar4;
  ulonglong uVar5;
  longlong lVar6;
  byte *pbVar7;
  byte *pbVar8;
  ulonglong uVar9;
  char *pcVar10;
  byte bVar11;
  byte *pbVar12;
  char local_res18;
  ulonglong local_res20;
  
  pcVar10 = (char *)(ulonglong)param_3;
  if (param_4 != (undefined4 *)0x0) {
    *param_4 = 0;
  }
  bVar11 = *param_1;
  pbVar8 = param_1;
  while (iVar2 = isspace((uint)bVar11), iVar2 != 0) {
    pbVar8 = pbVar8 + 1;
    bVar11 = *pbVar8;
  }
  bVar11 = *pbVar8;
  if ((bVar11 - 0x2b & 0xfd) == 0) {
    pbVar8 = pbVar8 + 1;
  }
  else {
    bVar11 = 0x2b;
  }
  pbVar12 = pbVar8;
  if (param_3 == 0) {
LAB_14002610e:
    bVar1 = *pbVar8;
    if (bVar1 == 0x30) {
      if ((pbVar8[1] + 0xa8 & 0xdf) != 0) {
        pcVar10 = (char *)0x8;
        goto LAB_140026133;
      }
      pcVar10 = (char *)0x10;
LAB_1400261e2:
      pbVar8 = pbVar8 + 2;
      pbVar12 = pbVar8;
      goto LAB_140026136;
    }
    pcVar10 = (char *)0xa;
  }
  else {
    if (0x22 < param_3 - 2) goto LAB_1400261ce;
    if ((int)param_3 < 1) goto LAB_14002610e;
    if (((param_3 == 0x10) && (*pbVar8 == 0x30)) && ((pbVar8[1] + 0xa8 & 0xdf) == 0))
    goto LAB_1400261e2;
LAB_140026136:
    for (; bVar1 = *pbVar8, bVar1 == 0x30; pbVar8 = pbVar8 + 1) {
LAB_140026133:
    }
  }
  local_res20 = 0;
  local_res18 = '\0';
  iVar2 = tolower((int)(char)bVar1);
  pcVar3 = FUN_1400290b0("0123456789abcdefghijklmnopqrstuvwxyz",(byte)iVar2,pcVar10);
  pbVar7 = pbVar8;
  uVar5 = 0;
  while (uVar9 = uVar5, pcVar3 != (char *)0x0) {
    local_res18 = (char)pcVar3 + 'P';
    pbVar7 = pbVar7 + 1;
    iVar2 = tolower((int)(char)*pbVar7);
    pcVar3 = FUN_1400290b0("0123456789abcdefghijklmnopqrstuvwxyz",(byte)iVar2,pcVar10);
    uVar5 = (longlong)local_res18 + (longlong)pcVar10 * uVar9;
    local_res20 = uVar9;
  }
  if (pbVar12 != pbVar7) {
    lVar6 = (longlong)(pbVar7 + -(longlong)pcVar10[0x1400592d8]) - (longlong)pbVar8;
    if ((-1 < lVar6) &&
       (((pbVar7 + -(longlong)pcVar10[0x1400592d8] != pbVar8 && -1 < lVar6 ||
         (uVar9 < uVar9 - (longlong)local_res18)) ||
        ((uVar9 - (longlong)local_res18) / (ulonglong)pcVar10 != local_res20)))) {
      puVar4 = __doserrno();
      *puVar4 = 0x22;
      if (param_4 != (undefined4 *)0x0) {
        *param_4 = 1;
      }
      uVar9 = 0xffffffffffffffff;
      bVar11 = 0x2b;
    }
    uVar5 = -uVar9;
    if (bVar11 != 0x2d) {
      uVar5 = uVar9;
    }
    if (param_2 == (undefined8 *)0x0) {
      return uVar5;
    }
    *param_2 = pbVar7;
    return uVar5;
  }
LAB_1400261ce:
  if (param_2 != (undefined8 *)0x0) {
    *param_2 = param_1;
  }
  return 0;
}

