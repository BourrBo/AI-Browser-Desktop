// FUN_1400107b8 @ 1400107b8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_1400107b8(longlong *param_1,longlong *param_2,longlong *param_3,undefined8 param_4)

{
  char cVar1;
  undefined8 *puVar2;
  LPVOID pvVar3;
  LPVOID *ppvVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  longlong *plVar7;
  longlong *plVar8;
  undefined8 *puVar9;
  uint uVar10;
  undefined8 *puVar11;
  longlong *plVar12;
  LPVOID *ppvVar13;
  longlong *plVar14;
  undefined1 auStack_108 [32];
  uint local_e8;
  ulonglong *local_e0;
  longlong *local_d8;
  LPVOID *local_d0;
  undefined8 *local_c8;
  longlong *local_c0;
  longlong *local_b8;
  longlong *local_b0;
  ulonglong local_a8;
  undefined8 uStack_a0;
  undefined8 local_98;
  undefined8 local_90;
  LPVOID local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  ulonglong local_70;
  longlong local_68 [4];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStack_108;
  local_e8 = 0;
  local_d8 = param_3;
  local_b8 = param_2;
  local_b0 = param_2;
  FUN_140009964(param_2,param_1,param_3,param_4);
  local_e8 = 1;
  plVar12 = (longlong *)*param_2;
  plVar8 = (longlong *)*plVar12;
  local_c0 = plVar12;
  if (plVar8 != plVar12) {
    do {
      puVar11 = (undefined8 *)plVar8[5];
      puVar6 = (undefined8 *)*puVar11;
      local_c8 = puVar11;
      while (puVar6 != puVar11) {
        ppvVar4 = (LPVOID *)puVar6[6];
        local_d0 = ppvVar4;
        for (ppvVar13 = (LPVOID *)puVar6[5]; ppvVar13 != ppvVar4; ppvVar13 = ppvVar13 + 4) {
          uStack_80 = 0;
          local_78 = 0;
          local_70 = 7;
          local_88 = (LPVOID)0x0;
          plVar14 = local_d8;
          uVar10 = local_e8;
          while( true ) {
            local_a8 = 0;
            uStack_a0 = 0;
            local_98 = 0;
            local_90 = 0;
            ppvVar4 = ppvVar13;
            if ((LPVOID)0x7 < ppvVar13[3]) {
              ppvVar4 = *ppvVar13;
            }
            FUN_140001b00(&local_a8,ppvVar4,(ulonglong)ppvVar13[2]);
            local_e8 = uVar10 | 2;
            puVar11 = (undefined8 *)*plVar14;
            puVar2 = (undefined8 *)*puVar11;
            while (puVar2 != puVar11) {
              local_e0 = FUN_14002434c(local_68,&local_a8,(short *)(puVar2 + 4),puVar2 + 8);
              if (&local_a8 != local_e0) {
                FID_conflict__Tidy_deallocate((longlong *)&local_a8);
                FUN_140027850(&local_a8,local_e0,0x20);
                local_e0[2] = 0;
                local_e0[3] = 7;
                *(undefined2 *)local_e0 = 0;
              }
              FID_conflict__Tidy_deallocate(local_68);
              puVar5 = (undefined8 *)puVar2[2];
              plVar14 = local_d8;
              if (*(char *)((longlong)puVar5 + 0x19) == '\0') {
                cVar1 = *(char *)((longlong)*puVar5 + 0x19);
                puVar2 = puVar5;
                puVar5 = (undefined8 *)*puVar5;
                while (cVar1 == '\0') {
                  cVar1 = *(char *)((longlong)*puVar5 + 0x19);
                  puVar2 = puVar5;
                  puVar5 = (undefined8 *)*puVar5;
                }
              }
              else {
                puVar5 = (undefined8 *)puVar2[1];
                puVar9 = puVar2;
                while ((puVar2 = puVar5, *(char *)((longlong)puVar2 + 0x19) == '\0' &&
                       (puVar9 == (undefined8 *)puVar2[2]))) {
                  puVar9 = puVar2;
                  puVar5 = (undefined8 *)puVar2[1];
                }
              }
            }
            FID_conflict__Tidy_deallocate((longlong *)&local_88);
            FUN_140027850(&local_88,&local_a8,0x20);
            local_98 = 0;
            local_90 = 7;
            local_a8 = local_a8 & 0xffffffffffff0000;
            cVar1 = FUN_140007cc4(&local_88,(short *)ppvVar13);
            plVar12 = local_c0;
            puVar11 = local_c8;
            ppvVar4 = local_d0;
            uVar10 = uVar10 & 0xfffffffd;
            local_e8 = uVar10;
            if (cVar1 == '\0') break;
            if (ppvVar13 != &local_88) {
              FUN_14000e9a4(ppvVar13,&local_88);
            }
          }
          if (7 < local_70) {
            pvVar3 = local_88;
            if ((0xfff < local_70 * 2 + 2) &&
               (pvVar3 = *(LPVOID *)((longlong)local_88 + -8),
               0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
              FUN_14002d050();
            }
            thunk_FUN_14002d0c8(pvVar3);
          }
        }
        puVar2 = (undefined8 *)puVar6[2];
        if (*(char *)((longlong)puVar2 + 0x19) == '\0') {
          cVar1 = *(char *)((longlong)*puVar2 + 0x19);
          puVar6 = puVar2;
          puVar2 = (undefined8 *)*puVar2;
          while (cVar1 == '\0') {
            cVar1 = *(char *)((longlong)*puVar2 + 0x19);
            puVar6 = puVar2;
            puVar2 = (undefined8 *)*puVar2;
          }
        }
        else {
          puVar2 = (undefined8 *)puVar6[1];
          puVar5 = puVar6;
          while ((puVar6 = puVar2, *(char *)((longlong)puVar6 + 0x19) == '\0' &&
                 (puVar5 == (undefined8 *)puVar6[2]))) {
            puVar5 = puVar6;
            puVar2 = (undefined8 *)puVar6[1];
          }
        }
      }
      plVar14 = (longlong *)plVar8[2];
      if (*(char *)((longlong)plVar14 + 0x19) == '\0') {
        cVar1 = *(char *)(*plVar14 + 0x19);
        plVar8 = plVar14;
        plVar14 = (longlong *)*plVar14;
        while (cVar1 == '\0') {
          cVar1 = *(char *)(*plVar14 + 0x19);
          plVar8 = plVar14;
          plVar14 = (longlong *)*plVar14;
        }
      }
      else {
        plVar14 = (longlong *)plVar8[1];
        plVar7 = plVar8;
        while ((plVar8 = plVar14, *(char *)((longlong)plVar8 + 0x19) == '\0' &&
               (plVar7 == (longlong *)plVar8[2]))) {
          plVar7 = plVar8;
          plVar14 = (longlong *)plVar8[1];
        }
      }
      param_2 = local_b8;
    } while (plVar8 != plVar12);
  }
  return param_2;
}

