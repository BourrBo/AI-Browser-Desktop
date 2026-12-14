// FUN_140027100 @ 140027100

/* WARNING: Removing unreachable block (ram,0x0001400271ca) */
/* WARNING: Removing unreachable block (ram,0x00014002713a) */
/* WARNING: Removing unreachable block (ram,0x000140027113) */

undefined8 FUN_140027100(void)

{
  int *piVar1;
  uint *puVar2;
  longlong lVar3;
  uint uVar4;
  undefined8 uVar5;
  byte bVar6;
  uint uVar7;
  uint uVar8;
  byte in_XCR0;
  
  piVar1 = (int *)cpuid_basic_info(0);
  uVar8 = 0;
  puVar2 = (uint *)cpuid_Version_info(1);
  uVar4 = puVar2[3];
  if ((piVar1[2] == 0x49656e69 && piVar1[3] == 0x6c65746e) && piVar1[1] == 0x756e6547) {
    DAT_140071378 = 0xffffffffffffffff;
    uVar7 = *puVar2 & 0xfff3ff0;
    DAT_140071370 = 0x8000;
    if ((((uVar7 == 0x106c0) || (uVar7 == 0x20660)) || (uVar7 == 0x20670)) ||
       ((uVar7 - 0x30650 < 0x21 &&
        ((0x100010001U >> ((ulonglong)(uVar7 - 0x30650) & 0x3f) & 1) != 0)))) {
      DAT_140073928 = DAT_140073928 | 1;
    }
  }
  if (6 < *piVar1) {
    lVar3 = cpuid_Extended_Feature_Enumeration_info(7);
    uVar8 = *(uint *)(lVar3 + 4);
    if ((uVar8 >> 9 & 1) != 0) {
      DAT_140073928 = DAT_140073928 | 2;
    }
  }
  DAT_140071368 = 1;
  DAT_14007136c = 2;
  if ((uVar4 >> 0x14 & 1) != 0) {
    DAT_140071368 = 2;
    DAT_14007136c = 6;
    if (((uVar4 >> 0x1b & 1) != 0) && ((uVar4 >> 0x1c & 1) != 0)) {
      uVar5 = xinuse(0);
      bVar6 = in_XCR0 & (byte)uVar5;
      if ((bVar6 & 6) == 6) {
        DAT_14007136c = 0xe;
        DAT_140071368 = 3;
        if ((uVar8 & 0x20) != 0) {
          DAT_140071368 = 5;
          DAT_14007136c = 0x2e;
          if (((uVar8 & 0xd0030000) == 0xd0030000) && ((bVar6 & 0xe0) == 0xe0)) {
            DAT_14007136c = 0x6e;
            DAT_140071368 = 6;
          }
        }
      }
    }
  }
  return 0;
}

