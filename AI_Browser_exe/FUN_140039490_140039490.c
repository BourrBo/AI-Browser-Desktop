// FUN_140039490 @ 140039490

undefined8 FUN_140039490(ulonglong *param_1)

{
  undefined1 (*pauVar1) [16];
  double *pdVar2;
  longlong *plVar3;
  bool bVar4;
  byte bVar5;
  char cVar6;
  int iVar7;
  undefined1 (*pauVar8) [16];
  rsize_t rVar9;
  byte *pbVar10;
  char *pcVar11;
  uint uVar12;
  byte *pbVar13;
  longlong lVar14;
  byte bVar15;
  ulonglong uVar16;
  ulonglong uVar17;
  ulonglong *puVar18;
  double local_res8;
  
  *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x10;
  iVar7 = (int)param_1[6];
  if (iVar7 < 0) {
    iVar7 = (-(uint)((*(char *)((longlong)param_1 + 0x39) + 0xbfU & 0xdf) != 0) & 0xfffffff9) + 0xd;
    *(int *)(param_1 + 6) = iVar7;
  }
  else if ((iVar7 == 0) &&
          ((*(char *)((longlong)param_1 + 0x39) == 'g' ||
           (*(char *)((longlong)param_1 + 0x39) == 'G')))) {
    *(undefined4 *)(param_1 + 6) = 1;
    iVar7 = 1;
  }
  pauVar1 = (undefined1 (*) [16])(param_1 + 10);
  bVar4 = FUN_140035694((longlong)pauVar1,(longlong)(iVar7 + 0x15d),param_1[1]);
  uVar16 = 0x200;
  if (bVar4) {
    uVar12 = (uint)param_1[6];
  }
  else {
    if (param_1[0x8b] == 0) {
      iVar7 = 0x200;
    }
    else {
      iVar7 = (int)(param_1[0x8a] >> 1);
    }
    uVar12 = iVar7 - 0x15d;
    *(uint *)(param_1 + 6) = uVar12;
  }
  pauVar8 = (undefined1 (*) [16])param_1[0x8b];
  if ((undefined1 (*) [16])param_1[0x8b] == (undefined1 (*) [16])0x0) {
    pauVar8 = pauVar1;
  }
  param_1[8] = (ulonglong)pauVar8;
  pdVar2 = (double *)param_1[3];
  param_1[3] = (ulonglong)(pdVar2 + 1);
  pauVar8 = (undefined1 (*) [16])param_1[0x8b];
  local_res8 = *pdVar2;
  if (pauVar8 == (undefined1 (*) [16])0x0) {
    puVar18 = param_1 + 0x4a;
    rVar9 = 0x200;
    pauVar8 = pauVar1;
  }
  else {
    puVar18 = (ulonglong *)(*pauVar8 + (param_1[0x8a] >> 1));
    rVar9 = param_1[0x8a] >> 1;
    uVar16 = param_1[0x8a] >> 1;
  }
  FUN_1400459c4(&local_res8,pauVar8,uVar16,(char *)puVar18,rVar9,
                (int)*(char *)((longlong)param_1 + 0x39),uVar12,*param_1,1,(longlong *)param_1[1]);
  uVar12 = (uint)param_1[5] >> 5;
  uVar16 = (ulonglong)uVar12;
  if (((uVar12 & 1) != 0) && ((int)param_1[6] == 0)) {
    plVar3 = (longlong *)param_1[1];
    if ((char)plVar3[5] == '\0') {
      FUN_140039d50(plVar3);
    }
    pbVar10 = (byte *)param_1[8];
    plVar3 = (longlong *)plVar3[3];
    uVar17 = (ulonglong)*pbVar10;
    if (*(char *)(uVar17 + plVar3[0x22]) != 'e') {
      do {
        pbVar10 = pbVar10 + 1;
        uVar17 = (ulonglong)*pbVar10;
      } while ((*(byte *)(*plVar3 + uVar17 * 2) & 4) != 0);
    }
    bVar4 = *(char *)(uVar17 + plVar3[0x22]) == 'x';
    if (bVar4) {
      uVar17 = (ulonglong)pbVar10[2];
    }
    pbVar13 = pbVar10 + 2;
    if (!bVar4) {
      pbVar13 = pbVar10;
    }
    bVar5 = **(byte **)plVar3[0x1f];
    uVar16 = CONCAT71((int7)((ulonglong)plVar3[0x1f] >> 8),bVar5);
    *pbVar13 = bVar5;
    do {
      pbVar13 = pbVar13 + 1;
      bVar5 = *pbVar13;
      uVar16 = CONCAT71((int7)(uVar16 >> 8),bVar5);
      bVar15 = (byte)uVar17;
      *pbVar13 = bVar15;
      uVar17 = (ulonglong)bVar5;
    } while (bVar15 != 0);
  }
  bVar5 = *(char *)((longlong)param_1 + 0x39) + 0xb9;
  uVar16 = CONCAT71((int7)(uVar16 >> 8),bVar5);
  if (((bVar5 & 0xdf) == 0) &&
     (uVar12 = (uint)param_1[5] >> 5, uVar16 = (ulonglong)uVar12, (uVar12 & 1) == 0)) {
    plVar3 = (longlong *)param_1[1];
    if ((char)plVar3[5] == '\0') {
      FUN_140039d50(plVar3);
    }
    uVar16 = FUN_1400376b4((char *)param_1[8],plVar3 + 3);
  }
  pcVar11 = (char *)param_1[8];
  cVar6 = *pcVar11;
  if (cVar6 == '-') {
    *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x40;
    pcVar11 = pcVar11 + 1;
    param_1[8] = (ulonglong)pcVar11;
    cVar6 = *pcVar11;
  }
  if (((byte)(cVar6 + 0xb7U) < 0x26) &&
     ((0x2100000021U >> ((ulonglong)(byte)(cVar6 + 0xb7U) & 0x3f) & 1) != 0)) {
    *(uint *)(param_1 + 5) = (uint)param_1[5] & 0xfffffff7;
    *(undefined1 *)((longlong)param_1 + 0x39) = 0x73;
  }
  lVar14 = -1;
  do {
    lVar14 = lVar14 + 1;
  } while (pcVar11[lVar14] != '\0');
  *(int *)(param_1 + 9) = (int)lVar14;
  return CONCAT71((int7)(uVar16 >> 8),1);
}

