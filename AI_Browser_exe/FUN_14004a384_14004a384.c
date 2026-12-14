// FUN_14004a384 @ 14004a384

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_14004a384(longlong param_1)

{
  byte *pbVar1;
  longlong *plVar2;
  int iVar3;
  byte bVar4;
  ushort *puVar5;
  int *piVar6;
  undefined *puVar7;
  undefined8 uVar8;
  undefined **ppuVar9;
  undefined4 *puVar10;
  LPWSTR pWVar11;
  LPWSTR pWVar12;
  LPWSTR pWVar13;
  LPWSTR pWVar14;
  LPWSTR pWVar15;
  LPWSTR pWVar16;
  LPWSTR pWVar17;
  LPWSTR pWVar18;
  LPWSTR pWVar19;
  LPWSTR pWVar20;
  LPWSTR pWVar21;
  LPWSTR pWVar22;
  LPWSTR pWVar23;
  LPWSTR pWVar24;
  LPWSTR pWVar25;
  LPWSTR pWVar26;
  LPWSTR pWVar27;
  LPWSTR pWVar28;
  LPWSTR pWVar29;
  LPWSTR pWVar30;
  LPWSTR pWVar31;
  byte *pbVar32;
  undefined **ppuVar33;
  byte *pbVar34;
  longlong local_38 [2];
  
  puVar10 = (undefined4 *)0x0;
  local_38[1] = 0;
  local_38[0] = param_1;
  if ((*(longlong *)(param_1 + 0x140) == 0) && (*(longlong *)(param_1 + 0x148) == 0)) {
    ppuVar9 = (undefined **)0x0;
    ppuVar33 = &PTR_DAT_1400714c0;
LAB_14004a833:
    piVar6 = *(int **)(param_1 + 0xf0);
    if (piVar6 != (int *)0x0) {
      LOCK();
      *piVar6 = *piVar6 + -1;
      UNLOCK();
    }
    piVar6 = *(int **)(param_1 + 0xe0);
    if (piVar6 != (int *)0x0) {
      LOCK();
      iVar3 = *piVar6;
      *piVar6 = *piVar6 + -1;
      UNLOCK();
      if (iVar3 == 1) {
        FUN_1400403b4(*(LPVOID *)(param_1 + 0xf8));
        FUN_1400403b4(*(LPVOID *)(param_1 + 0xe0));
      }
    }
    *(undefined4 **)(param_1 + 0xf0) = puVar10;
    uVar8 = 0;
    *(undefined ***)(param_1 + 0xe0) = ppuVar9;
    *(undefined ***)(param_1 + 0xf8) = ppuVar33;
  }
  else {
    ppuVar33 = _calloc_base(1,0x98);
    FUN_1400403b4((LPVOID)0x0);
    if (ppuVar33 != (undefined **)0x0) {
      ppuVar9 = _calloc_base(1,4);
      FUN_1400403b4((LPVOID)0x0);
      puVar7 = PTR_DAT_1400714c8;
      if (ppuVar9 != (undefined **)0x0) {
        if (*(longlong *)(param_1 + 0x140) == 0) {
          *ppuVar33 = PTR_DAT_1400714c0;
          ppuVar33[1] = puVar7;
          puVar7 = PTR_DAT_1400714d8;
          ppuVar33[2] = PTR_DAT_1400714d0;
          ppuVar33[3] = puVar7;
          puVar7 = PTR_DAT_1400714e8;
          ppuVar33[4] = PTR_DAT_1400714e0;
          ppuVar33[5] = puVar7;
          puVar7 = PTR_DAT_1400714f8;
          ppuVar33[6] = PTR_DAT_1400714f0;
          ppuVar33[7] = puVar7;
          puVar7 = PTR_DAT_140071508;
          ppuVar33[8] = PTR_DAT_140071500;
          ppuVar33[9] = puVar7;
          puVar7 = PTR_DAT_140071518;
          ppuVar33[10] = _DAT_140071510;
          ppuVar33[0xb] = puVar7;
          puVar7 = PTR_DAT_140071528;
          ppuVar33[0xc] = PTR_DAT_140071520;
          ppuVar33[0xd] = puVar7;
          puVar7 = PTR_DAT_140071538;
          ppuVar33[0xe] = PTR_DAT_140071530;
          ppuVar33[0xf] = puVar7;
          puVar7 = PTR_DAT_140071548;
          ppuVar33[0x10] = PTR_DAT_140071540;
          ppuVar33[0x11] = puVar7;
          ppuVar33[0x12] = PTR_DAT_140071550;
        }
        else {
          puVar10 = _calloc_base(1,4);
          FUN_1400403b4((LPVOID)0x0);
          if (puVar10 == (undefined4 *)0x0) {
            FUN_1400403b4(ppuVar33);
            ppuVar33 = ppuVar9;
            goto LAB_14004a424;
          }
          puVar5 = *(ushort **)(param_1 + 0x140);
          pWVar11 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x15,
                                  (longlong *)(ppuVar33 + 3));
          pWVar12 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x14,
                                  (longlong *)(ppuVar33 + 4));
          pWVar13 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x16,
                                  (longlong *)(ppuVar33 + 5));
          pWVar14 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x17,
                                  (longlong *)(ppuVar33 + 6));
          pWVar15 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x18,
                                  (longlong *)(ppuVar33 + 7));
          pWVar16 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x50,
                                  (longlong *)(ppuVar33 + 8));
          pWVar17 = FUN_140047a50((__crt_locale_pointers *)local_38,1,puVar5,0x51,
                                  (longlong *)(ppuVar33 + 9));
          pWVar18 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x1a,
                                  (longlong *)(ppuVar33 + 10));
          pWVar19 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x19,
                                  (longlong *)((longlong)ppuVar33 + 0x51));
          pWVar20 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x54,
                                  (longlong *)((longlong)ppuVar33 + 0x52));
          pWVar21 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x55,
                                  (longlong *)((longlong)ppuVar33 + 0x53));
          pWVar22 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x56,
                                  (longlong *)((longlong)ppuVar33 + 0x54));
          pWVar23 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x57,
                                  (longlong *)((longlong)ppuVar33 + 0x55));
          pWVar24 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x52,
                                  (longlong *)((longlong)ppuVar33 + 0x56));
          pWVar25 = FUN_140047a50((__crt_locale_pointers *)local_38,0,puVar5,0x53,
                                  (longlong *)((longlong)ppuVar33 + 0x57));
          pWVar26 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0x15,
                                  (longlong *)(ppuVar33 + 0xd));
          pWVar27 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0x14,
                                  (longlong *)(ppuVar33 + 0xe));
          pWVar28 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0x16,
                                  (longlong *)(ppuVar33 + 0xf));
          pWVar29 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0x17,
                                  (longlong *)(ppuVar33 + 0x10));
          pWVar30 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0x50,
                                  (longlong *)(ppuVar33 + 0x11));
          pWVar31 = FUN_140047a50((__crt_locale_pointers *)local_38,2,puVar5,0x51,
                                  (longlong *)(ppuVar33 + 0x12));
          if ((int)pWVar31 != 0 ||
              ((((((((((((((((((((int)pWVar11 != 0 || (int)pWVar12 != 0) || (int)pWVar13 != 0) ||
                              (int)pWVar14 != 0) || (int)pWVar15 != 0) || (int)pWVar16 != 0) ||
                           (int)pWVar17 != 0) || (int)pWVar18 != 0) || (int)pWVar19 != 0) ||
                        (int)pWVar20 != 0) || (int)pWVar21 != 0) || (int)pWVar22 != 0) ||
                     (int)pWVar23 != 0) || (int)pWVar24 != 0) || (int)pWVar25 != 0) ||
                  (int)pWVar26 != 0) || (int)pWVar27 != 0) || (int)pWVar28 != 0) ||
               (int)pWVar29 != 0) || (int)pWVar30 != 0)) {
            __acrt_locale_free_monetary((longlong)ppuVar33);
            FUN_1400403b4(ppuVar33);
            FUN_1400403b4(ppuVar9);
            FUN_1400403b4(puVar10);
            return 1;
          }
          pbVar32 = ppuVar33[7];
          bVar4 = *pbVar32;
          while (bVar4 != 0) {
            if ((byte)(bVar4 - 0x30) < 10) {
              *pbVar32 = bVar4 - 0x30;
LAB_14004a754:
              pbVar32 = pbVar32 + 1;
            }
            else {
              pbVar34 = pbVar32;
              if (bVar4 != 0x3b) goto LAB_14004a754;
              do {
                pbVar1 = pbVar34 + 1;
                *pbVar34 = *pbVar1;
                pbVar34 = pbVar34 + 1;
              } while (*pbVar1 != 0);
            }
            bVar4 = *pbVar32;
          }
        }
        plVar2 = (longlong *)(param_1 + 0xf8);
        *ppuVar33 = *(undefined **)*plVar2;
        ppuVar33[1] = *(undefined **)(*plVar2 + 8);
        ppuVar33[2] = *(undefined **)(*plVar2 + 0x10);
        ppuVar33[0xb] = *(undefined **)(*plVar2 + 0x58);
        ppuVar33[0xc] = *(undefined **)(*plVar2 + 0x60);
        *(undefined4 *)ppuVar9 = 1;
        if (puVar10 != (undefined4 *)0x0) {
          *puVar10 = 1;
        }
        goto LAB_14004a833;
      }
LAB_14004a424:
      FUN_1400403b4(ppuVar33);
    }
    uVar8 = 1;
  }
  return uVar8;
}

