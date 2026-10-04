/*
 * Decompiled with CFR 0.152.
 */
package kr;

import java.io.IOException;
import kr.Obuffer;
import kr.SerialHelper;

final class SynthesisFilter {
    private float[] pgz;
    private float[] rxd;
    private float[] fix;
    private int uyu;
    private float[] dh;
    private int xhq;
    private float vsi;
    private float[] lod;
    private float[] fpr = new float[32];
    private static final double ok = Math.PI;
    private static final float qdf = (float)(1.0 / (2.0 * Math.cos(0.04908738521234052)));
    private static final float fuc = (float)(1.0 / (2.0 * Math.cos(0.14726215563702155)));
    private static final float szb = (float)(1.0 / (2.0 * Math.cos(0.2454369260617026)));
    private static final float xpf = (float)(1.0 / (2.0 * Math.cos(0.3436116964863836)));
    private static final float uec = (float)(1.0 / (2.0 * Math.cos(0.44178646691106466)));
    private static final float hsx = (float)(1.0 / (2.0 * Math.cos(0.5399612373357456)));
    private static final float laa = (float)(1.0 / (2.0 * Math.cos(0.6381360077604268)));
    private static final float pog = (float)(1.0 / (2.0 * Math.cos(0.7363107781851077)));
    private static final float qcd = (float)(1.0 / (2.0 * Math.cos(0.8344855486097889)));
    private static final float iql = (float)(1.0 / (2.0 * Math.cos(0.9326603190344698)));
    private static final float qvf = (float)(1.0 / (2.0 * Math.cos(1.030835089459151)));
    private static final float rrm = (float)(1.0 / (2.0 * Math.cos(1.1290098598838318)));
    private static final float hxb = (float)(1.0 / (2.0 * Math.cos(1.227184630308513)));
    private static final float nus = (float)(1.0 / (2.0 * Math.cos(1.325359400733194)));
    private static final float ye = (float)(1.0 / (2.0 * Math.cos(1.423534171157875)));
    private static final float lwl = (float)(1.0 / (2.0 * Math.cos(1.521708941582556)));
    private static final float khv = (float)(1.0 / (2.0 * Math.cos(0.09817477042468103)));
    private static final float ab = (float)(1.0 / (2.0 * Math.cos(0.2945243112740431)));
    private static final float bxd = (float)(1.0 / (2.0 * Math.cos(0.4908738521234052)));
    private static final float erf = (float)(1.0 / (2.0 * Math.cos(0.6872233929727672)));
    private static final float rjw = (float)(1.0 / (2.0 * Math.cos(0.8835729338221293)));
    private static final float tju = (float)(1.0 / (2.0 * Math.cos(1.0799224746714913)));
    private static final float zgq = (float)(1.0 / (2.0 * Math.cos(1.2762720155208536)));
    private static final float tfl = (float)(1.0 / (2.0 * Math.cos(1.4726215563702154)));
    private static final float lrq = (float)(1.0 / (2.0 * Math.cos(0.19634954084936207)));
    private static final float tbd = (float)(1.0 / (2.0 * Math.cos(0.5890486225480862)));
    private static final float wzg = (float)(1.0 / (2.0 * Math.cos(0.9817477042468103)));
    private static final float vey = (float)(1.0 / (2.0 * Math.cos(1.3744467859455345)));
    private static final float ntvh = (float)(1.0 / (2.0 * Math.cos(0.39269908169872414)));
    private static final float ecf = (float)(1.0 / (2.0 * Math.cos(1.1780972450961724)));
    private static final float mwu = (float)(1.0 / (2.0 * Math.cos(0.7853981633974483)));
    private static float[] paf = null;
    private static float[][] atq = null;

    public SynthesisFilter(int channelnumber, float factor, float[] eq0) {
        if (paf == null) {
            paf = SynthesisFilter.xr();
            atq = SynthesisFilter.nu(paf, 16);
        }
        this.pgz = new float[512];
        this.rxd = new float[512];
        this.dh = new float[32];
        this.xhq = channelnumber;
        this.vsi = factor;
        this.mri(this.lod);
        this.ui();
    }

    public void mri(float[] eq0) {
        this.lod = eq0;
        if (this.lod == null) {
            this.lod = new float[32];
            for (int i = 0; i < 32; ++i) {
                this.lod[i] = 1.0f;
            }
        }
        if (this.lod.length < 32) {
            throw new IllegalArgumentException("eq0");
        }
    }

    public void ui() {
        for (int p = 0; p < 512; ++p) {
            this.rxd[p] = 0.0f;
            this.pgz[p] = 0.0f;
        }
        for (int p2 = 0; p2 < 32; ++p2) {
            this.dh[p2] = 0.0f;
        }
        this.fix = this.pgz;
        this.uyu = 15;
    }

    public void yu(float sample, int subbandnumber) {
        this.dh[subbandnumber] = this.lod[subbandnumber] * sample;
    }

    public void cfgj(float[] s) {
        for (int i = 31; i >= 0; --i) {
            this.dh[i] = s[i] * this.lod[i];
        }
    }

    private void vye() {
        float new_v31 = 0.0f;
        float new_v30 = 0.0f;
        float new_v29 = 0.0f;
        float new_v28 = 0.0f;
        float new_v27 = 0.0f;
        float new_v26 = 0.0f;
        float new_v25 = 0.0f;
        float new_v24 = 0.0f;
        float new_v23 = 0.0f;
        float new_v22 = 0.0f;
        float new_v21 = 0.0f;
        float new_v20 = 0.0f;
        float new_v19 = 0.0f;
        float new_v18 = 0.0f;
        float new_v17 = 0.0f;
        float new_v16 = 0.0f;
        float new_v15 = 0.0f;
        float new_v14 = 0.0f;
        float new_v13 = 0.0f;
        float new_v12 = 0.0f;
        float new_v11 = 0.0f;
        float new_v10 = 0.0f;
        float new_v9 = 0.0f;
        float new_v8 = 0.0f;
        float new_v7 = 0.0f;
        float new_v6 = 0.0f;
        float new_v5 = 0.0f;
        float new_v4 = 0.0f;
        float new_v3 = 0.0f;
        float new_v2 = 0.0f;
        float new_v1 = 0.0f;
        float new_v0 = 0.0f;
        float[] s = this.dh;
        float s0 = s[0];
        float s1 = s[1];
        float s2 = s[2];
        float s3 = s[3];
        float s4 = s[4];
        float s5 = s[5];
        float s6 = s[6];
        float s7 = s[7];
        float s8 = s[8];
        float s9 = s[9];
        float s10 = s[10];
        float s11 = s[11];
        float s12 = s[12];
        float s13 = s[13];
        float s14 = s[14];
        float s15 = s[15];
        float s16 = s[16];
        float s17 = s[17];
        float s18 = s[18];
        float s19 = s[19];
        float s20 = s[20];
        float s21 = s[21];
        float s22 = s[22];
        float s23 = s[23];
        float s24 = s[24];
        float s25 = s[25];
        float s26 = s[26];
        float s27 = s[27];
        float s28 = s[28];
        float s29 = s[29];
        float s30 = s[30];
        float s31 = s[31];
        float p0 = s0 + s31;
        float p1 = s1 + s30;
        float p2 = s2 + s29;
        float p3 = s3 + s28;
        float p4 = s4 + s27;
        float p5 = s5 + s26;
        float p6 = s6 + s25;
        float p7 = s7 + s24;
        float p8 = s8 + s23;
        float p9 = s9 + s22;
        float p10 = s10 + s21;
        float p11 = s11 + s20;
        float p12 = s12 + s19;
        float p13 = s13 + s18;
        float p14 = s14 + s17;
        float p15 = s15 + s16;
        float pp0 = p0 + p15;
        float pp1 = p1 + p14;
        float pp2 = p2 + p13;
        float pp3 = p3 + p12;
        float pp4 = p4 + p11;
        float pp5 = p5 + p10;
        float pp6 = p6 + p9;
        float pp7 = p7 + p8;
        float pp8 = (p0 - p15) * khv;
        float pp9 = (p1 - p14) * ab;
        float pp10 = (p2 - p13) * bxd;
        float pp11 = (p3 - p12) * erf;
        float pp12 = (p4 - p11) * rjw;
        float pp13 = (p5 - p10) * tju;
        float pp14 = (p6 - p9) * zgq;
        float pp15 = (p7 - p8) * tfl;
        p0 = pp0 + pp7;
        p1 = pp1 + pp6;
        p2 = pp2 + pp5;
        p3 = pp3 + pp4;
        p4 = (pp0 - pp7) * lrq;
        p5 = (pp1 - pp6) * tbd;
        p6 = (pp2 - pp5) * wzg;
        p7 = (pp3 - pp4) * vey;
        p8 = pp8 + pp15;
        p9 = pp9 + pp14;
        p10 = pp10 + pp13;
        p11 = pp11 + pp12;
        p12 = (pp8 - pp15) * lrq;
        p13 = (pp9 - pp14) * tbd;
        p14 = (pp10 - pp13) * wzg;
        p15 = (pp11 - pp12) * vey;
        pp0 = p0 + p3;
        pp1 = p1 + p2;
        pp2 = (p0 - p3) * ntvh;
        pp3 = (p1 - p2) * ecf;
        pp4 = p4 + p7;
        pp5 = p5 + p6;
        pp6 = (p4 - p7) * ntvh;
        pp7 = (p5 - p6) * ecf;
        pp8 = p8 + p11;
        pp9 = p9 + p10;
        pp10 = (p8 - p11) * ntvh;
        pp11 = (p9 - p10) * ecf;
        pp12 = p12 + p15;
        pp13 = p13 + p14;
        pp14 = (p12 - p15) * ntvh;
        pp15 = (p13 - p14) * ecf;
        p0 = pp0 + pp1;
        p1 = (pp0 - pp1) * mwu;
        p2 = pp2 + pp3;
        p3 = (pp2 - pp3) * mwu;
        p4 = pp4 + pp5;
        p5 = (pp4 - pp5) * mwu;
        p6 = pp6 + pp7;
        p7 = (pp6 - pp7) * mwu;
        p8 = pp8 + pp9;
        p9 = (pp8 - pp9) * mwu;
        p10 = pp10 + pp11;
        p11 = (pp10 - pp11) * mwu;
        p12 = pp12 + pp13;
        p13 = (pp12 - pp13) * mwu;
        p14 = pp14 + pp15;
        p15 = (pp14 - pp15) * mwu;
        new_v12 = p7;
        new_v4 = p7 + p5;
        new_v19 = -new_v4 - p6;
        new_v27 = -p6 - p7 - p4;
        new_v14 = p15;
        new_v10 = p15 + p11;
        new_v6 = new_v10 + p13;
        new_v2 = p15 + p13 + p9;
        new_v17 = -new_v2 - p14;
        float tmp1 = -p14 - p15 - p10 - p11;
        new_v21 = tmp1 - p13;
        new_v29 = -p14 - p15 - p12 - p8;
        new_v25 = tmp1 - p12;
        new_v31 = -p0;
        new_v0 = p1;
        new_v8 = p3;
        new_v23 = -p3 - p2;
        p0 = (s0 - s31) * qdf;
        p1 = (s1 - s30) * fuc;
        p2 = (s2 - s29) * szb;
        p3 = (s3 - s28) * xpf;
        p4 = (s4 - s27) * uec;
        p5 = (s5 - s26) * hsx;
        p6 = (s6 - s25) * laa;
        p7 = (s7 - s24) * pog;
        p8 = (s8 - s23) * qcd;
        p9 = (s9 - s22) * iql;
        p10 = (s10 - s21) * qvf;
        p11 = (s11 - s20) * rrm;
        p12 = (s12 - s19) * hxb;
        p13 = (s13 - s18) * nus;
        p14 = (s14 - s17) * ye;
        p15 = (s15 - s16) * lwl;
        pp0 = p0 + p15;
        pp1 = p1 + p14;
        pp2 = p2 + p13;
        pp3 = p3 + p12;
        pp4 = p4 + p11;
        pp5 = p5 + p10;
        pp6 = p6 + p9;
        pp7 = p7 + p8;
        pp8 = (p0 - p15) * khv;
        pp9 = (p1 - p14) * ab;
        pp10 = (p2 - p13) * bxd;
        pp11 = (p3 - p12) * erf;
        pp12 = (p4 - p11) * rjw;
        pp13 = (p5 - p10) * tju;
        pp14 = (p6 - p9) * zgq;
        pp15 = (p7 - p8) * tfl;
        p0 = pp0 + pp7;
        p1 = pp1 + pp6;
        p2 = pp2 + pp5;
        p3 = pp3 + pp4;
        p4 = (pp0 - pp7) * lrq;
        p5 = (pp1 - pp6) * tbd;
        p6 = (pp2 - pp5) * wzg;
        p7 = (pp3 - pp4) * vey;
        p8 = pp8 + pp15;
        p9 = pp9 + pp14;
        p10 = pp10 + pp13;
        p11 = pp11 + pp12;
        p12 = (pp8 - pp15) * lrq;
        p13 = (pp9 - pp14) * tbd;
        p14 = (pp10 - pp13) * wzg;
        p15 = (pp11 - pp12) * vey;
        pp0 = p0 + p3;
        pp1 = p1 + p2;
        pp2 = (p0 - p3) * ntvh;
        pp3 = (p1 - p2) * ecf;
        pp4 = p4 + p7;
        pp5 = p5 + p6;
        pp6 = (p4 - p7) * ntvh;
        pp7 = (p5 - p6) * ecf;
        pp8 = p8 + p11;
        pp9 = p9 + p10;
        pp10 = (p8 - p11) * ntvh;
        pp11 = (p9 - p10) * ecf;
        pp12 = p12 + p15;
        pp13 = p13 + p14;
        pp14 = (p12 - p15) * ntvh;
        pp15 = (p13 - p14) * ecf;
        p0 = pp0 + pp1;
        p1 = (pp0 - pp1) * mwu;
        p2 = pp2 + pp3;
        p3 = (pp2 - pp3) * mwu;
        p4 = pp4 + pp5;
        p5 = (pp4 - pp5) * mwu;
        p6 = pp6 + pp7;
        p7 = (pp6 - pp7) * mwu;
        p8 = pp8 + pp9;
        p9 = (pp8 - pp9) * mwu;
        p10 = pp10 + pp11;
        p11 = (pp10 - pp11) * mwu;
        p12 = pp12 + pp13;
        p13 = (pp12 - pp13) * mwu;
        p14 = pp14 + pp15;
        new_v15 = p15 = (pp14 - pp15) * mwu;
        new_v13 = p15 + p7;
        new_v11 = new_v13 + p11;
        new_v5 = new_v11 + p5 + p13;
        new_v9 = p15 + p11 + p3;
        new_v7 = new_v9 + p13;
        tmp1 = p13 + p15 + p9;
        new_v1 = tmp1 + p1;
        new_v16 = -new_v1 - p14;
        new_v3 = tmp1 + p5 + p7;
        new_v18 = -new_v3 - p6 - p14;
        tmp1 = -p10 - p11 - p14 - p15;
        new_v22 = tmp1 - p13 - p2 - p3;
        new_v20 = tmp1 - p13 - p5 - p6 - p7;
        new_v24 = tmp1 - p12 - p2 - p3;
        float tmp2 = p4 + p6 + p7;
        new_v26 = tmp1 - p12 - tmp2;
        tmp1 = -p8 - p12 - p14 - p15;
        new_v30 = tmp1 - p0;
        new_v28 = tmp1 - tmp2;
        float[] dest = this.fix;
        int pos = this.uyu;
        dest[0 + pos] = new_v0;
        dest[16 + pos] = new_v1;
        dest[32 + pos] = new_v2;
        dest[48 + pos] = new_v3;
        dest[64 + pos] = new_v4;
        dest[80 + pos] = new_v5;
        dest[96 + pos] = new_v6;
        dest[112 + pos] = new_v7;
        dest[128 + pos] = new_v8;
        dest[144 + pos] = new_v9;
        dest[160 + pos] = new_v10;
        dest[176 + pos] = new_v11;
        dest[192 + pos] = new_v12;
        dest[208 + pos] = new_v13;
        dest[224 + pos] = new_v14;
        dest[240 + pos] = new_v15;
        dest[256 + pos] = 0.0f;
        dest[272 + pos] = -new_v15;
        dest[288 + pos] = -new_v14;
        dest[304 + pos] = -new_v13;
        dest[320 + pos] = -new_v12;
        dest[336 + pos] = -new_v11;
        dest[352 + pos] = -new_v10;
        dest[368 + pos] = -new_v9;
        dest[384 + pos] = -new_v8;
        dest[400 + pos] = -new_v7;
        dest[416 + pos] = -new_v6;
        dest[432 + pos] = -new_v5;
        dest[448 + pos] = -new_v4;
        dest[464 + pos] = -new_v3;
        dest[480 + pos] = -new_v2;
        dest[496 + pos] = -new_v1;
        dest = this.fix == this.pgz ? this.rxd : this.pgz;
        dest[0 + pos] = -new_v0;
        dest[16 + pos] = new_v16;
        dest[32 + pos] = new_v17;
        dest[48 + pos] = new_v18;
        dest[64 + pos] = new_v19;
        dest[80 + pos] = new_v20;
        dest[96 + pos] = new_v21;
        dest[112 + pos] = new_v22;
        dest[128 + pos] = new_v23;
        dest[144 + pos] = new_v24;
        dest[160 + pos] = new_v25;
        dest[176 + pos] = new_v26;
        dest[192 + pos] = new_v27;
        dest[208 + pos] = new_v28;
        dest[224 + pos] = new_v29;
        dest[240 + pos] = new_v30;
        dest[256 + pos] = new_v31;
        dest[272 + pos] = new_v30;
        dest[288 + pos] = new_v29;
        dest[304 + pos] = new_v28;
        dest[320 + pos] = new_v27;
        dest[336 + pos] = new_v26;
        dest[352 + pos] = new_v25;
        dest[368 + pos] = new_v24;
        dest[384 + pos] = new_v23;
        dest[400 + pos] = new_v22;
        dest[416 + pos] = new_v21;
        dest[432 + pos] = new_v20;
        dest[448 + pos] = new_v19;
        dest[464 + pos] = new_v18;
        dest[480 + pos] = new_v17;
        dest[496 + pos] = new_v16;
    }

    private void wv() {
        float[] new_v = new float[32];
        float[] p = new float[16];
        float[] pp = new float[16];
        for (int i = 31; i >= 0; --i) {
            new_v[i] = 0.0f;
        }
        float[] x1 = this.dh;
        p[0] = x1[0] + x1[31];
        p[1] = x1[1] + x1[30];
        p[2] = x1[2] + x1[29];
        p[3] = x1[3] + x1[28];
        p[4] = x1[4] + x1[27];
        p[5] = x1[5] + x1[26];
        p[6] = x1[6] + x1[25];
        p[7] = x1[7] + x1[24];
        p[8] = x1[8] + x1[23];
        p[9] = x1[9] + x1[22];
        p[10] = x1[10] + x1[21];
        p[11] = x1[11] + x1[20];
        p[12] = x1[12] + x1[19];
        p[13] = x1[13] + x1[18];
        p[14] = x1[14] + x1[17];
        p[15] = x1[15] + x1[16];
        pp[0] = p[0] + p[15];
        pp[1] = p[1] + p[14];
        pp[2] = p[2] + p[13];
        pp[3] = p[3] + p[12];
        pp[4] = p[4] + p[11];
        pp[5] = p[5] + p[10];
        pp[6] = p[6] + p[9];
        pp[7] = p[7] + p[8];
        pp[8] = (p[0] - p[15]) * khv;
        pp[9] = (p[1] - p[14]) * ab;
        pp[10] = (p[2] - p[13]) * bxd;
        pp[11] = (p[3] - p[12]) * erf;
        pp[12] = (p[4] - p[11]) * rjw;
        pp[13] = (p[5] - p[10]) * tju;
        pp[14] = (p[6] - p[9]) * zgq;
        pp[15] = (p[7] - p[8]) * tfl;
        p[0] = pp[0] + pp[7];
        p[1] = pp[1] + pp[6];
        p[2] = pp[2] + pp[5];
        p[3] = pp[3] + pp[4];
        p[4] = (pp[0] - pp[7]) * lrq;
        p[5] = (pp[1] - pp[6]) * tbd;
        p[6] = (pp[2] - pp[5]) * wzg;
        p[7] = (pp[3] - pp[4]) * vey;
        p[8] = pp[8] + pp[15];
        p[9] = pp[9] + pp[14];
        p[10] = pp[10] + pp[13];
        p[11] = pp[11] + pp[12];
        p[12] = (pp[8] - pp[15]) * lrq;
        p[13] = (pp[9] - pp[14]) * tbd;
        p[14] = (pp[10] - pp[13]) * wzg;
        p[15] = (pp[11] - pp[12]) * vey;
        pp[0] = p[0] + p[3];
        pp[1] = p[1] + p[2];
        pp[2] = (p[0] - p[3]) * ntvh;
        pp[3] = (p[1] - p[2]) * ecf;
        pp[4] = p[4] + p[7];
        pp[5] = p[5] + p[6];
        pp[6] = (p[4] - p[7]) * ntvh;
        pp[7] = (p[5] - p[6]) * ecf;
        pp[8] = p[8] + p[11];
        pp[9] = p[9] + p[10];
        pp[10] = (p[8] - p[11]) * ntvh;
        pp[11] = (p[9] - p[10]) * ecf;
        pp[12] = p[12] + p[15];
        pp[13] = p[13] + p[14];
        pp[14] = (p[12] - p[15]) * ntvh;
        pp[15] = (p[13] - p[14]) * ecf;
        p[0] = pp[0] + pp[1];
        p[1] = (pp[0] - pp[1]) * mwu;
        p[2] = pp[2] + pp[3];
        p[3] = (pp[2] - pp[3]) * mwu;
        p[4] = pp[4] + pp[5];
        p[5] = (pp[4] - pp[5]) * mwu;
        p[6] = pp[6] + pp[7];
        p[7] = (pp[6] - pp[7]) * mwu;
        p[8] = pp[8] + pp[9];
        p[9] = (pp[8] - pp[9]) * mwu;
        p[10] = pp[10] + pp[11];
        p[11] = (pp[10] - pp[11]) * mwu;
        p[12] = pp[12] + pp[13];
        p[13] = (pp[12] - pp[13]) * mwu;
        p[14] = pp[14] + pp[15];
        p[15] = (pp[14] - pp[15]) * mwu;
        new_v[12] = p[7];
        new_v[4] = new_v[12] + p[5];
        new_v[19] = -new_v[4] - p[6];
        new_v[27] = -p[6] - p[7] - p[4];
        new_v[14] = p[15];
        new_v[10] = new_v[14] + p[11];
        new_v[6] = new_v[10] + p[13];
        new_v[2] = p[15] + p[13] + p[9];
        new_v[17] = -new_v[2] - p[14];
        float tmp1 = -p[14] - p[15] - p[10] - p[11];
        new_v[21] = tmp1 - p[13];
        new_v[29] = -p[14] - p[15] - p[12] - p[8];
        new_v[25] = tmp1 - p[12];
        new_v[31] = -p[0];
        new_v[0] = p[1];
        new_v[8] = p[3];
        new_v[23] = -new_v[8] - p[2];
        p[0] = (x1[0] - x1[31]) * qdf;
        p[1] = (x1[1] - x1[30]) * fuc;
        p[2] = (x1[2] - x1[29]) * szb;
        p[3] = (x1[3] - x1[28]) * xpf;
        p[4] = (x1[4] - x1[27]) * uec;
        p[5] = (x1[5] - x1[26]) * hsx;
        p[6] = (x1[6] - x1[25]) * laa;
        p[7] = (x1[7] - x1[24]) * pog;
        p[8] = (x1[8] - x1[23]) * qcd;
        p[9] = (x1[9] - x1[22]) * iql;
        p[10] = (x1[10] - x1[21]) * qvf;
        p[11] = (x1[11] - x1[20]) * rrm;
        p[12] = (x1[12] - x1[19]) * hxb;
        p[13] = (x1[13] - x1[18]) * nus;
        p[14] = (x1[14] - x1[17]) * ye;
        p[15] = (x1[15] - x1[16]) * lwl;
        pp[0] = p[0] + p[15];
        pp[1] = p[1] + p[14];
        pp[2] = p[2] + p[13];
        pp[3] = p[3] + p[12];
        pp[4] = p[4] + p[11];
        pp[5] = p[5] + p[10];
        pp[6] = p[6] + p[9];
        pp[7] = p[7] + p[8];
        pp[8] = (p[0] - p[15]) * khv;
        pp[9] = (p[1] - p[14]) * ab;
        pp[10] = (p[2] - p[13]) * bxd;
        pp[11] = (p[3] - p[12]) * erf;
        pp[12] = (p[4] - p[11]) * rjw;
        pp[13] = (p[5] - p[10]) * tju;
        pp[14] = (p[6] - p[9]) * zgq;
        pp[15] = (p[7] - p[8]) * tfl;
        p[0] = pp[0] + pp[7];
        p[1] = pp[1] + pp[6];
        p[2] = pp[2] + pp[5];
        p[3] = pp[3] + pp[4];
        p[4] = (pp[0] - pp[7]) * lrq;
        p[5] = (pp[1] - pp[6]) * tbd;
        p[6] = (pp[2] - pp[5]) * wzg;
        p[7] = (pp[3] - pp[4]) * vey;
        p[8] = pp[8] + pp[15];
        p[9] = pp[9] + pp[14];
        p[10] = pp[10] + pp[13];
        p[11] = pp[11] + pp[12];
        p[12] = (pp[8] - pp[15]) * lrq;
        p[13] = (pp[9] - pp[14]) * tbd;
        p[14] = (pp[10] - pp[13]) * wzg;
        p[15] = (pp[11] - pp[12]) * vey;
        pp[0] = p[0] + p[3];
        pp[1] = p[1] + p[2];
        pp[2] = (p[0] - p[3]) * ntvh;
        pp[3] = (p[1] - p[2]) * ecf;
        pp[4] = p[4] + p[7];
        pp[5] = p[5] + p[6];
        pp[6] = (p[4] - p[7]) * ntvh;
        pp[7] = (p[5] - p[6]) * ecf;
        pp[8] = p[8] + p[11];
        pp[9] = p[9] + p[10];
        pp[10] = (p[8] - p[11]) * ntvh;
        pp[11] = (p[9] - p[10]) * ecf;
        pp[12] = p[12] + p[15];
        pp[13] = p[13] + p[14];
        pp[14] = (p[12] - p[15]) * ntvh;
        pp[15] = (p[13] - p[14]) * ecf;
        p[0] = pp[0] + pp[1];
        p[1] = (pp[0] - pp[1]) * mwu;
        p[2] = pp[2] + pp[3];
        p[3] = (pp[2] - pp[3]) * mwu;
        p[4] = pp[4] + pp[5];
        p[5] = (pp[4] - pp[5]) * mwu;
        p[6] = pp[6] + pp[7];
        p[7] = (pp[6] - pp[7]) * mwu;
        p[8] = pp[8] + pp[9];
        p[9] = (pp[8] - pp[9]) * mwu;
        p[10] = pp[10] + pp[11];
        p[11] = (pp[10] - pp[11]) * mwu;
        p[12] = pp[12] + pp[13];
        p[13] = (pp[12] - pp[13]) * mwu;
        p[14] = pp[14] + pp[15];
        p[15] = (pp[14] - pp[15]) * mwu;
        new_v[15] = p[15];
        new_v[13] = new_v[15] + p[7];
        new_v[11] = new_v[13] + p[11];
        new_v[5] = new_v[11] + p[5] + p[13];
        new_v[9] = p[15] + p[11] + p[3];
        new_v[7] = new_v[9] + p[13];
        tmp1 = p[13] + p[15] + p[9];
        new_v[1] = tmp1 + p[1];
        new_v[16] = -new_v[1] - p[14];
        new_v[3] = tmp1 + p[5] + p[7];
        new_v[18] = -new_v[3] - p[6] - p[14];
        tmp1 = -p[10] - p[11] - p[14] - p[15];
        new_v[22] = tmp1 - p[13] - p[2] - p[3];
        new_v[20] = tmp1 - p[13] - p[5] - p[6] - p[7];
        new_v[24] = tmp1 - p[12] - p[2] - p[3];
        float tmp2 = p[4] + p[6] + p[7];
        new_v[26] = tmp1 - p[12] - tmp2;
        tmp1 = -p[8] - p[12] - p[14] - p[15];
        new_v[30] = tmp1 - p[0];
        new_v[28] = tmp1 - tmp2;
        x1 = new_v;
        float[] dest = this.fix;
        dest[0 + this.uyu] = x1[0];
        dest[16 + this.uyu] = x1[1];
        dest[32 + this.uyu] = x1[2];
        dest[48 + this.uyu] = x1[3];
        dest[64 + this.uyu] = x1[4];
        dest[80 + this.uyu] = x1[5];
        dest[96 + this.uyu] = x1[6];
        dest[112 + this.uyu] = x1[7];
        dest[128 + this.uyu] = x1[8];
        dest[144 + this.uyu] = x1[9];
        dest[160 + this.uyu] = x1[10];
        dest[176 + this.uyu] = x1[11];
        dest[192 + this.uyu] = x1[12];
        dest[208 + this.uyu] = x1[13];
        dest[224 + this.uyu] = x1[14];
        dest[240 + this.uyu] = x1[15];
        dest[256 + this.uyu] = 0.0f;
        dest[272 + this.uyu] = -x1[15];
        dest[288 + this.uyu] = -x1[14];
        dest[304 + this.uyu] = -x1[13];
        dest[320 + this.uyu] = -x1[12];
        dest[336 + this.uyu] = -x1[11];
        dest[352 + this.uyu] = -x1[10];
        dest[368 + this.uyu] = -x1[9];
        dest[384 + this.uyu] = -x1[8];
        dest[400 + this.uyu] = -x1[7];
        dest[416 + this.uyu] = -x1[6];
        dest[432 + this.uyu] = -x1[5];
        dest[448 + this.uyu] = -x1[4];
        dest[464 + this.uyu] = -x1[3];
        dest[480 + this.uyu] = -x1[2];
        dest[496 + this.uyu] = -x1[1];
    }

    private void bkf(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[0 + dvp] * dp[0] + vp[15 + dvp] * dp[1] + vp[14 + dvp] * dp[2] + vp[13 + dvp] * dp[3] + vp[12 + dvp] * dp[4] + vp[11 + dvp] * dp[5] + vp[10 + dvp] * dp[6] + vp[9 + dvp] * dp[7] + vp[8 + dvp] * dp[8] + vp[7 + dvp] * dp[9] + vp[6 + dvp] * dp[10] + vp[5 + dvp] * dp[11] + vp[4 + dvp] * dp[12] + vp[3 + dvp] * dp[13] + vp[2 + dvp] * dp[14] + vp[1 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void zdo(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[1 + dvp] * dp[0] + vp[0 + dvp] * dp[1] + vp[15 + dvp] * dp[2] + vp[14 + dvp] * dp[3] + vp[13 + dvp] * dp[4] + vp[12 + dvp] * dp[5] + vp[11 + dvp] * dp[6] + vp[10 + dvp] * dp[7] + vp[9 + dvp] * dp[8] + vp[8 + dvp] * dp[9] + vp[7 + dvp] * dp[10] + vp[6 + dvp] * dp[11] + vp[5 + dvp] * dp[12] + vp[4 + dvp] * dp[13] + vp[3 + dvp] * dp[14] + vp[2 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void uzz(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[2 + dvp] * dp[0] + vp[1 + dvp] * dp[1] + vp[0 + dvp] * dp[2] + vp[15 + dvp] * dp[3] + vp[14 + dvp] * dp[4] + vp[13 + dvp] * dp[5] + vp[12 + dvp] * dp[6] + vp[11 + dvp] * dp[7] + vp[10 + dvp] * dp[8] + vp[9 + dvp] * dp[9] + vp[8 + dvp] * dp[10] + vp[7 + dvp] * dp[11] + vp[6 + dvp] * dp[12] + vp[5 + dvp] * dp[13] + vp[4 + dvp] * dp[14] + vp[3 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void yqs(Obuffer buffer) {
        float[] vp = this.fix;
        boolean idx = false;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[3 + dvp] * dp[0] + vp[2 + dvp] * dp[1] + vp[1 + dvp] * dp[2] + vp[0 + dvp] * dp[3] + vp[15 + dvp] * dp[4] + vp[14 + dvp] * dp[5] + vp[13 + dvp] * dp[6] + vp[12 + dvp] * dp[7] + vp[11 + dvp] * dp[8] + vp[10 + dvp] * dp[9] + vp[9 + dvp] * dp[10] + vp[8 + dvp] * dp[11] + vp[7 + dvp] * dp[12] + vp[6 + dvp] * dp[13] + vp[5 + dvp] * dp[14] + vp[4 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void bwkp(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[4 + dvp] * dp[0] + vp[3 + dvp] * dp[1] + vp[2 + dvp] * dp[2] + vp[1 + dvp] * dp[3] + vp[0 + dvp] * dp[4] + vp[15 + dvp] * dp[5] + vp[14 + dvp] * dp[6] + vp[13 + dvp] * dp[7] + vp[12 + dvp] * dp[8] + vp[11 + dvp] * dp[9] + vp[10 + dvp] * dp[10] + vp[9 + dvp] * dp[11] + vp[8 + dvp] * dp[12] + vp[7 + dvp] * dp[13] + vp[6 + dvp] * dp[14] + vp[5 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void mdr(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[5 + dvp] * dp[0] + vp[4 + dvp] * dp[1] + vp[3 + dvp] * dp[2] + vp[2 + dvp] * dp[3] + vp[1 + dvp] * dp[4] + vp[0 + dvp] * dp[5] + vp[15 + dvp] * dp[6] + vp[14 + dvp] * dp[7] + vp[13 + dvp] * dp[8] + vp[12 + dvp] * dp[9] + vp[11 + dvp] * dp[10] + vp[10 + dvp] * dp[11] + vp[9 + dvp] * dp[12] + vp[8 + dvp] * dp[13] + vp[7 + dvp] * dp[14] + vp[6 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void ufa(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[6 + dvp] * dp[0] + vp[5 + dvp] * dp[1] + vp[4 + dvp] * dp[2] + vp[3 + dvp] * dp[3] + vp[2 + dvp] * dp[4] + vp[1 + dvp] * dp[5] + vp[0 + dvp] * dp[6] + vp[15 + dvp] * dp[7] + vp[14 + dvp] * dp[8] + vp[13 + dvp] * dp[9] + vp[12 + dvp] * dp[10] + vp[11 + dvp] * dp[11] + vp[10 + dvp] * dp[12] + vp[9 + dvp] * dp[13] + vp[8 + dvp] * dp[14] + vp[7 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void auh(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[7 + dvp] * dp[0] + vp[6 + dvp] * dp[1] + vp[5 + dvp] * dp[2] + vp[4 + dvp] * dp[3] + vp[3 + dvp] * dp[4] + vp[2 + dvp] * dp[5] + vp[1 + dvp] * dp[6] + vp[0 + dvp] * dp[7] + vp[15 + dvp] * dp[8] + vp[14 + dvp] * dp[9] + vp[13 + dvp] * dp[10] + vp[12 + dvp] * dp[11] + vp[11 + dvp] * dp[12] + vp[10 + dvp] * dp[13] + vp[9 + dvp] * dp[14] + vp[8 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void tim(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[8 + dvp] * dp[0] + vp[7 + dvp] * dp[1] + vp[6 + dvp] * dp[2] + vp[5 + dvp] * dp[3] + vp[4 + dvp] * dp[4] + vp[3 + dvp] * dp[5] + vp[2 + dvp] * dp[6] + vp[1 + dvp] * dp[7] + vp[0 + dvp] * dp[8] + vp[15 + dvp] * dp[9] + vp[14 + dvp] * dp[10] + vp[13 + dvp] * dp[11] + vp[12 + dvp] * dp[12] + vp[11 + dvp] * dp[13] + vp[10 + dvp] * dp[14] + vp[9 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void sqq(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[9 + dvp] * dp[0] + vp[8 + dvp] * dp[1] + vp[7 + dvp] * dp[2] + vp[6 + dvp] * dp[3] + vp[5 + dvp] * dp[4] + vp[4 + dvp] * dp[5] + vp[3 + dvp] * dp[6] + vp[2 + dvp] * dp[7] + vp[1 + dvp] * dp[8] + vp[0 + dvp] * dp[9] + vp[15 + dvp] * dp[10] + vp[14 + dvp] * dp[11] + vp[13 + dvp] * dp[12] + vp[12 + dvp] * dp[13] + vp[11 + dvp] * dp[14] + vp[10 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void zlf(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[10 + dvp] * dp[0] + vp[9 + dvp] * dp[1] + vp[8 + dvp] * dp[2] + vp[7 + dvp] * dp[3] + vp[6 + dvp] * dp[4] + vp[5 + dvp] * dp[5] + vp[4 + dvp] * dp[6] + vp[3 + dvp] * dp[7] + vp[2 + dvp] * dp[8] + vp[1 + dvp] * dp[9] + vp[0 + dvp] * dp[10] + vp[15 + dvp] * dp[11] + vp[14 + dvp] * dp[12] + vp[13 + dvp] * dp[13] + vp[12 + dvp] * dp[14] + vp[11 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void eby(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[11 + dvp] * dp[0] + vp[10 + dvp] * dp[1] + vp[9 + dvp] * dp[2] + vp[8 + dvp] * dp[3] + vp[7 + dvp] * dp[4] + vp[6 + dvp] * dp[5] + vp[5 + dvp] * dp[6] + vp[4 + dvp] * dp[7] + vp[3 + dvp] * dp[8] + vp[2 + dvp] * dp[9] + vp[1 + dvp] * dp[10] + vp[0 + dvp] * dp[11] + vp[15 + dvp] * dp[12] + vp[14 + dvp] * dp[13] + vp[13 + dvp] * dp[14] + vp[12 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void dhq(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[12 + dvp] * dp[0] + vp[11 + dvp] * dp[1] + vp[10 + dvp] * dp[2] + vp[9 + dvp] * dp[3] + vp[8 + dvp] * dp[4] + vp[7 + dvp] * dp[5] + vp[6 + dvp] * dp[6] + vp[5 + dvp] * dp[7] + vp[4 + dvp] * dp[8] + vp[3 + dvp] * dp[9] + vp[2 + dvp] * dp[10] + vp[1 + dvp] * dp[11] + vp[0 + dvp] * dp[12] + vp[15 + dvp] * dp[13] + vp[14 + dvp] * dp[14] + vp[13 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void poi(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[13 + dvp] * dp[0] + vp[12 + dvp] * dp[1] + vp[11 + dvp] * dp[2] + vp[10 + dvp] * dp[3] + vp[9 + dvp] * dp[4] + vp[8 + dvp] * dp[5] + vp[7 + dvp] * dp[6] + vp[6 + dvp] * dp[7] + vp[5 + dvp] * dp[8] + vp[4 + dvp] * dp[9] + vp[3 + dvp] * dp[10] + vp[2 + dvp] * dp[11] + vp[1 + dvp] * dp[12] + vp[0 + dvp] * dp[13] + vp[15 + dvp] * dp[14] + vp[14 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void knp(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[14 + dvp] * dp[0] + vp[13 + dvp] * dp[1] + vp[12 + dvp] * dp[2] + vp[11 + dvp] * dp[3] + vp[10 + dvp] * dp[4] + vp[9 + dvp] * dp[5] + vp[8 + dvp] * dp[6] + vp[7 + dvp] * dp[7] + vp[6 + dvp] * dp[8] + vp[5 + dvp] * dp[9] + vp[4 + dvp] * dp[10] + vp[3 + dvp] * dp[11] + vp[2 + dvp] * dp[12] + vp[1 + dvp] * dp[13] + vp[0 + dvp] * dp[14] + vp[15 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void ygn(Obuffer buffer) {
        float[] vp = this.fix;
        float[] tmpOut = this.fpr;
        int dvp = 0;
        for (int i = 0; i < 32; ++i) {
            float pcm_sample;
            float[] dp = atq[i];
            tmpOut[i] = pcm_sample = (vp[15 + dvp] * dp[0] + vp[14 + dvp] * dp[1] + vp[13 + dvp] * dp[2] + vp[12 + dvp] * dp[3] + vp[11 + dvp] * dp[4] + vp[10 + dvp] * dp[5] + vp[9 + dvp] * dp[6] + vp[8 + dvp] * dp[7] + vp[7 + dvp] * dp[8] + vp[6 + dvp] * dp[9] + vp[5 + dvp] * dp[10] + vp[4 + dvp] * dp[11] + vp[3 + dvp] * dp[12] + vp[2 + dvp] * dp[13] + vp[1 + dvp] * dp[14] + vp[0 + dvp] * dp[15]) * this.vsi;
            dvp += 16;
        }
    }

    private void jx(Obuffer buffer) {
        switch (this.uyu) {
            case 0: {
                this.bkf(buffer);
                break;
            }
            case 1: {
                this.zdo(buffer);
                break;
            }
            case 2: {
                this.uzz(buffer);
                break;
            }
            case 3: {
                this.yqs(buffer);
                break;
            }
            case 4: {
                this.bwkp(buffer);
                break;
            }
            case 5: {
                this.mdr(buffer);
                break;
            }
            case 6: {
                this.ufa(buffer);
                break;
            }
            case 7: {
                this.auh(buffer);
                break;
            }
            case 8: {
                this.tim(buffer);
                break;
            }
            case 9: {
                this.sqq(buffer);
                break;
            }
            case 10: {
                this.zlf(buffer);
                break;
            }
            case 11: {
                this.eby(buffer);
                break;
            }
            case 12: {
                this.dhq(buffer);
                break;
            }
            case 13: {
                this.poi(buffer);
                break;
            }
            case 14: {
                this.knp(buffer);
                break;
            }
            case 15: {
                this.ygn(buffer);
            }
        }
        if (buffer != null) {
            buffer.appendSamples(this.xhq, this.fpr);
        }
    }

    public void ife(Obuffer buffer) {
        this.vye();
        this.jx(buffer);
        this.uyu = this.uyu + 1 & 0xF;
        this.fix = this.fix == this.pgz ? this.rxd : this.pgz;
        for (int p = 0; p < 32; ++p) {
            this.dh[p] = 0.0f;
        }
    }

    private static float[] xr() {
        try {
            Class<Float> elemType = Float.TYPE;
            Object o = SerialHelper.obr("sfd.ser", elemType, 512);
            return (float[])o;
        }
        catch (IOException ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    private static float[][] nu(float[] array, int blockSize) {
        int size = array.length / blockSize;
        float[][] split = new float[size][];
        for (int i = 0; i < size; ++i) {
            split[i] = SynthesisFilter.rk(array, i * blockSize, blockSize);
        }
        return split;
    }

    private static float[] rk(float[] array, int offs, int len) {
        if (offs + len > array.length) {
            len = array.length - offs;
        }
        if (len < 0) {
            len = 0;
        }
        float[] subarray = new float[len];
        for (int i = 0; i < len; ++i) {
            subarray[i] = array[offs + i];
        }
        return subarray;
    }
}

