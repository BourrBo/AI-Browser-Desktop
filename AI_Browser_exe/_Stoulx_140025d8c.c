// _Stoulx @ 140025d8c

/* Library Function - Single Match
    _Stoulx
   
   Library: Visual Studio 2019 Release */

uint _Stoulx(byte *param_1,undefined8 *param_2,uint param_3,undefined4 *param_4)

{
  uint uVar1;
  byte bVar2;
  int iVar3;
  char *pcVar4;
  ulong *puVar5;
  longlong lVar6;
  byte *pbVar7;
  byte *pbVar8;
  uint uVar9;
  byte bVar10;
  byte *pbVar11;
  char local_res18;
  uint local_58;
  
  local_res18 = '\0';
  if (param_4 != (undefined4 *)0x0) {
    *param_4 = 0;
  }
  bVar10 = *param_1;
  pbVar8 = param_1;
  while (iVar3 = isspace((uint)bVar10), iVar3 != 0) {
    pbVar8 = pbVar8 + 1;
    bVar10 = *pbVar8;
  }
  bVar10 = *pbVar8;
  if ((bVar10 - 0x2b & 0xfd) == 0) {
    pbVar8 = pbVar8 + 1;
  }
  else {
    bVar10 = 0x2b;
  }
  pbVar11 = pbVar8;
  if (param_3 == 0) {
LAB_140025e2b:
    bVar2 = *pbVar8;
    if (bVar2 == 0x30) {
      if ((pbVar8[1] + 0xa8 & 0xdf) != 0) {
        param_3 = 8;
        goto LAB_140025e50;
      }
      param_3 = 0x10;
LAB_140025ef2:
      pbVar8 = pbVar8 + 2;
      pbVar11 = pbVar8;
      goto LAB_140025e53;
    }
    param_3 = 10;
  }
  else {
    if (0x22 < param_3 - 2) goto LAB_140025ee1;
    if ((int)param_3 < 1) goto LAB_140025e2b;
    if (((param_3 == 0x10) && (*pbVar8 == 0x30)) && ((pbVar8[1] + 0xa8 & 0xdf) == 0))
    goto LAB_140025ef2;
LAB_140025e53:
    for (; bVar2 = *pbVar8, bVar2 == 0x30; pbVar8 = pbVar8 + 1) {
LAB_140025e50:
    }
  }
  uVar9 = 0;
  local_58 = 0;
  iVar3 = tolower((int)(char)bVar2);
  pcVar4 = FUN_1400290b0("0123456789abcdefghijklmnopqrstuvwxyz",(byte)iVar3,
                         (char *)(ulonglong)param_3);
  pbVar7 = pbVar8;
  if (pcVar4 != (char *)0x0) {
    do {
      local_58 = uVar9;
      local_res18 = (char)pcVar4 + -0x60;
      pbVar7 = pbVar7 + 1;
      uVar9 = local_58 * param_3 + (int)local_res18;
      iVar3 = tolower((int)(char)*pbVar7);
      pcVar4 = FUN_1400290b0("0123456789abcdefghijklmnopqrstuvwxyz",(byte)iVar3,
                             (char *)(ulonglong)param_3);
    } while (pcVar4 != (char *)0x0);
  }
  if (pbVar11 != pbVar7) {
    lVar6 = (longlong)(pbVar7 + -(longlong)(char)(&DAT_140059288)[param_3]) - (longlong)pbVar8;
    if ((-1 < lVar6) &&
       (((pbVar7 + -(longlong)(char)(&DAT_140059288)[param_3] != pbVar8 && -1 < lVar6 ||
         (uVar9 < uVar9 - (int)local_res18)) || ((uVar9 - (int)local_res18) / param_3 != local_58)))
       ) {
      puVar5 = __doserrno();
      *puVar5 = 0x22;
      if (param_4 != (undefined4 *)0x0) {
        *param_4 = 1;
      }
      uVar9 = 0xffffffff;
      bVar10 = 0x2b;
    }
    uVar1 = -uVar9;
    if (bVar10 != 0x2d) {
      uVar1 = uVar9;
    }
    if (param_2 == (undefined8 *)0x0) {
      return uVar1;
    }
    *param_2 = pbVar7;
    return uVar1;
  }
LAB_140025ee1:
  if (param_2 != (undefined8 *)0x0) {
    *param_2 = param_1;
  }
  return 0;
}

