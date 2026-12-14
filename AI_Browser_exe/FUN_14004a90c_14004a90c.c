// FUN_14004a90c @ 14004a90c

undefined8 FUN_14004a90c(longlong param_1)

{
  byte *pbVar1;
  int iVar2;
  byte bVar3;
  longlong *plVar4;
  ushort *puVar5;
  int *piVar6;
  undefined *puVar7;
  undefined **ppuVar8;
  undefined **ppuVar9;
  LPWSTR pWVar10;
  LPWSTR pWVar11;
  LPWSTR pWVar12;
  LPWSTR pWVar13;
  LPWSTR pWVar14;
  byte *pbVar15;
  undefined **ppuVar16;
  byte *pbVar17;
  undefined8 uVar18;
  longlong local_38 [2];
  
  ppuVar9 = (undefined **)0x0;
  local_38[1] = 0;
  local_38[0] = param_1;
  if ((*(longlong *)(param_1 + 0x148) == 0) && (*(longlong *)(param_1 + 0x140) == 0)) {
    ppuVar16 = &PTR_DAT_1400714c0;
    ppuVar8 = ppuVar9;
LAB_14004ab85:
    piVar6 = *(int **)(param_1 + 0xe8);
    if (piVar6 != (int *)0x0) {
      LOCK();
      *piVar6 = *piVar6 + -1;
      UNLOCK();
    }
    piVar6 = *(int **)(param_1 + 0xe0);
    if (piVar6 != (int *)0x0) {
      LOCK();
      iVar2 = *piVar6;
      *piVar6 = *piVar6 + -1;
      UNLOCK();
      if (iVar2 == 1) {
        FUN_1400403b4(*(LPVOID *)(param_1 + 0xe0));
        FUN_1400403b4(*(LPVOID *)(param_1 + 0xf8));
      }
    }
    *(undefined ***)(param_1 + 0xe8) = ppuVar9;
    *(undefined ***)(param_1 + 0xe0) = ppuVar8;
    *(undefined ***)(param_1 + 0xf8) = ppuVar16;
    return 0;
  }
  uVar18 = 1;
  ppuVar16 = _calloc_base(1,0x98);
  if (ppuVar16 == (undefined **)0x0) {
    return 1;
  }
  plVar4 = *(longlong **)(param_1 + 0xf8);
  puVar7 = (undefined *)plVar4[1];
  *ppuVar16 = (undefined *)*plVar4;
  ppuVar16[1] = puVar7;
  puVar7 = (undefined *)plVar4[3];
  ppuVar16[2] = (undefined *)plVar4[2];
  ppuVar16[3] = puVar7;
  puVar7 = (undefined *)plVar4[5];
  ppuVar16[4] = (undefined *)plVar4[4];
  ppuVar16[5] = puVar7;
  puVar7 = (undefined *)plVar4[7];
  ppuVar16[6] = (undefined *)plVar4[6];
  ppuVar16[7] = puVar7;
  puVar7 = (undefined *)plVar4[9];
  ppuVar16[8] = (undefined *)plVar4[8];
  ppuVar16[9] = puVar7;
  puVar7 = (undefined *)plVar4[0xb];
  ppuVar16[10] = (undefined *)plVar4[10];
  ppuVar16[0xb] = puVar7;
  puVar7 = (undefined *)plVar4[0xd];
  ppuVar16[0xc] = (undefined *)plVar4[0xc];
  ppuVar16[0xd] = puVar7;
  puVar7 = (undefined *)plVar4[0xf];
  ppuVar16[0xe] = (undefined *)plVar4[0xe];
  ppuVar16[0xf] = puVar7;
  puVar7 = (undefined *)plVar4[0x11];
  ppuVar16[0x10] = (undefined *)plVar4[0x10];
  ppuVar16[0x11] = puVar7;
  ppuVar16[0x12] = (undefined *)plVar4[0x12];
  ppuVar8 = _malloc_base(4);
  FUN_1400403b4((LPVOID)0x0);
  if (ppuVar8 != (undefined **)0x0) {
    *(undefined4 *)ppuVar8 = 0;
    if (*(longlong *)(param_1 + 0x148) == 0) {
      *ppuVar16 = PTR_DAT_1400714c0;
      ppuVar16[1] = PTR_DAT_1400714c8;
      ppuVar16[2] = PTR_DAT_1400714d0;
      ppuVar16[0xb] = PTR_DAT_140071518;
      ppuVar16[0xc] = PTR_DAT_140071520;
      *(undefined4 *)ppuVar8 = 1;
      goto LAB_14004ab85;
    }
    ppuVar9 = _malloc_base(4);
    FUN_1400403b4((LPVOID)0x0);
    if (ppuVar9 == (undefined **)0x0) {
      FUN_1400403b4(ppuVar16);
      ppuVar16 = ppuVar8;
    }
    else {
      *(undefined4 *)ppuVar9 = 0;
      puVar5 = *(ushort **)(param_1 + 0x148);
      pWVar10 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0xe,(longlong *)ppuVar16);
      pWVar11 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0xf,
                              (longlong *)(ppuVar16 + 1));
      pWVar12 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x10,
                              (longlong *)(ppuVar16 + 2));
      pWVar13 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0xe,
                              (longlong *)(ppuVar16 + 0xb));
      pWVar14 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0xf,
                              (longlong *)(ppuVar16 + 0xc));
      if ((int)pWVar14 == 0 &&
          ((((int)pWVar10 == 0 && (int)pWVar11 == 0) && (int)pWVar12 == 0) && (int)pWVar13 == 0)) {
        pbVar15 = ppuVar16[2];
        while (bVar3 = *pbVar15, bVar3 != 0) {
          if ((byte)(bVar3 - 0x30) < 10) {
            *pbVar15 = bVar3 - 0x30;
LAB_14004ab1f:
            pbVar15 = pbVar15 + 1;
          }
          else {
            pbVar17 = pbVar15;
            if (bVar3 != 0x3b) goto LAB_14004ab1f;
            do {
              pbVar1 = pbVar17 + 1;
              *pbVar17 = *pbVar1;
              pbVar17 = pbVar17 + 1;
            } while (*pbVar1 != 0);
          }
        }
        *(undefined4 *)ppuVar8 = 1;
        *(undefined4 *)ppuVar9 = 1;
        goto LAB_14004ab85;
      }
      __acrt_locale_free_numeric(ppuVar16);
      FUN_1400403b4(ppuVar16);
      FUN_1400403b4(ppuVar9);
      uVar18 = 0xffffffff;
      ppuVar16 = ppuVar8;
    }
  }
  FUN_1400403b4(ppuVar16);
  return uVar18;
}

