// FUN_1400396e4 @ 1400396e4

undefined8 FUN_1400396e4(ulonglong *param_1)

{
  undefined1 (*pauVar1) [16];
  byte bVar2;
  double *pdVar3;
  longlong *plVar4;
  bool bVar5;
  char cVar6;
  ushort uVar7;
  int iVar8;
  undefined1 (*pauVar9) [16];
  undefined7 uVar10;
  rsize_t rVar11;
  byte *pbVar12;
  char *pcVar13;
  uint uVar14;
  byte *pbVar15;
  longlong lVar16;
  byte bVar17;
  ulonglong uVar18;
  ulonglong *puVar19;
  double local_res8;
  
  *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x10;
  iVar8 = (int)param_1[6];
  if (iVar8 < 0) {
    iVar8 = (-(uint)((*(short *)((longlong)param_1 + 0x3a) - 0x41U & 0xffdf) != 0) & 0xfffffff9) +
            0xd;
    *(int *)(param_1 + 6) = iVar8;
  }
  else if ((iVar8 == 0) &&
          ((*(short *)((longlong)param_1 + 0x3a) == 0x67 ||
           (*(short *)((longlong)param_1 + 0x3a) == 0x47)))) {
    *(undefined4 *)(param_1 + 6) = 1;
    iVar8 = 1;
  }
  pauVar1 = (undefined1 (*) [16])(param_1 + 10);
  bVar5 = FUN_140035694((longlong)pauVar1,(longlong)(iVar8 + 0x15d),param_1[1]);
  uVar18 = 0x200;
  if (bVar5) {
    uVar14 = (uint)param_1[6];
  }
  else {
    if (param_1[0x8b] == 0) {
      iVar8 = 0x200;
    }
    else {
      iVar8 = (int)(param_1[0x8a] >> 1);
    }
    uVar14 = iVar8 - 0x15d;
    *(uint *)(param_1 + 6) = uVar14;
  }
  pauVar9 = (undefined1 (*) [16])param_1[0x8b];
  if ((undefined1 (*) [16])param_1[0x8b] == (undefined1 (*) [16])0x0) {
    pauVar9 = pauVar1;
  }
  param_1[8] = (ulonglong)pauVar9;
  pdVar3 = (double *)param_1[3];
  param_1[3] = (ulonglong)(pdVar3 + 1);
  pauVar9 = (undefined1 (*) [16])param_1[0x8b];
  local_res8 = *pdVar3;
  if (pauVar9 == (undefined1 (*) [16])0x0) {
    puVar19 = param_1 + 0x4a;
    rVar11 = 0x200;
    pauVar9 = pauVar1;
  }
  else {
    puVar19 = (ulonglong *)(*pauVar9 + (param_1[0x8a] >> 1));
    rVar11 = param_1[0x8a] >> 1;
    uVar18 = param_1[0x8a] >> 1;
  }
  FUN_1400459c4(&local_res8,pauVar9,uVar18,(char *)puVar19,rVar11,
                (int)*(char *)((longlong)param_1 + 0x3a),uVar14,*param_1,1,(longlong *)param_1[1]);
  if ((((uint)param_1[5] >> 5 & 1) != 0) && ((int)param_1[6] == 0)) {
    plVar4 = (longlong *)param_1[1];
    if ((char)plVar4[5] == '\0') {
      FUN_140039d50(plVar4);
    }
    pbVar12 = (byte *)param_1[8];
    plVar4 = (longlong *)plVar4[3];
    uVar18 = (ulonglong)*pbVar12;
    if (*(char *)(uVar18 + plVar4[0x22]) != 'e') {
      do {
        pbVar12 = pbVar12 + 1;
        uVar18 = (ulonglong)*pbVar12;
      } while ((*(byte *)(*plVar4 + uVar18 * 2) & 4) != 0);
    }
    bVar5 = *(char *)(uVar18 + plVar4[0x22]) == 'x';
    if (bVar5) {
      uVar18 = (ulonglong)pbVar12[2];
    }
    pbVar15 = pbVar12 + 2;
    if (!bVar5) {
      pbVar15 = pbVar12;
    }
    *pbVar15 = **(byte **)plVar4[0x1f];
    do {
      pbVar15 = pbVar15 + 1;
      bVar2 = *pbVar15;
      bVar17 = (byte)uVar18;
      *pbVar15 = bVar17;
      uVar18 = (ulonglong)bVar2;
    } while (bVar17 != 0);
  }
  uVar7 = *(short *)((longlong)param_1 + 0x3a) - 0x47;
  uVar18 = (ulonglong)uVar7;
  if (((uVar7 & 0xffdf) == 0) &&
     (uVar14 = (uint)param_1[5] >> 5, uVar18 = (ulonglong)uVar14, (uVar14 & 1) == 0)) {
    plVar4 = (longlong *)param_1[1];
    if ((char)plVar4[5] == '\0') {
      FUN_140039d50(plVar4);
    }
    uVar18 = FUN_1400376b4((char *)param_1[8],plVar4 + 3);
  }
  pcVar13 = (char *)param_1[8];
  cVar6 = *pcVar13;
  uVar10 = (undefined7)(uVar18 >> 8);
  if (cVar6 == '-') {
    *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x40;
    pcVar13 = pcVar13 + 1;
    param_1[8] = (ulonglong)pcVar13;
    cVar6 = *pcVar13;
  }
  if (((byte)(cVar6 + 0xb7U) < 0x26) &&
     ((0x2100000021U >> ((ulonglong)(byte)(cVar6 + 0xb7U) & 0x3f) & 1) != 0)) {
    *(uint *)(param_1 + 5) = (uint)param_1[5] & 0xfffffff7;
    uVar10 = 0;
    *(undefined2 *)((longlong)param_1 + 0x3a) = 0x73;
  }
  lVar16 = -1;
  do {
    lVar16 = lVar16 + 1;
  } while (pcVar13[lVar16] != '\0');
  *(int *)(param_1 + 9) = (int)lVar16;
  return CONCAT71(uVar10,1);
}

