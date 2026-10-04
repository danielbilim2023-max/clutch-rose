/*
 * Decompiled with CFR 0.152.
 */
package kr;

import kr.BitBuffer;
import kr.Bitstream;
import kr.FrameDecoder;
import kr.GrInfo;
import kr.Header;
import kr.HuffmanTables;
import kr.Obuffer;
import kr.SBI;
import kr.ScalefacBuffer;
import kr.ScalefacData;
import kr.SlenTable;
import kr.SynthesisFilter;

final class LayerIIIDecoder
implements FrameDecoder {
    final double kry = 1.3333333333333333;
    public int[] lle;
    private int emo = 0;
    private int[] cmh;
    private float[][][] zva;
    private float[][][] pybz;
    private float[] gmk;
    private float[][] tkk;
    private float[][] une;
    private int[] ykf;
    private Bitstream azr;
    private Header zvf;
    private SynthesisFilter pcs;
    private SynthesisFilter xqf;
    private Obuffer jmh;
    private int pcl;
    private BitBuffer qma;
    private GrInfo bqy;
    private ScalefacBuffer[] qff;
    private ScalefacBuffer[] mil;
    private int yhd;
    private int ozr;
    private int bwb;
    private int ij;
    private int llm;
    private int gfu;
    private int tlu;
    private float[] fyc = new float[32];
    private float[] krh = new float[32];
    private final int[] mii = new int[4];
    int[] iwx = new int[]{0};
    int[] wut = new int[]{0};
    int[] itf = new int[]{0};
    int[] wrqc = new int[]{0};
    int[] mmm = new int[576];
    float[] sdc = new float[576];
    float[] cwz = new float[18];
    float[] nvi = new float[36];
    private int nnk = 0;
    private static final int gk = 18;
    private static final int odb = 32;
    private static final int[][] bpm = new int[][]{{0, 0, 0, 0, 3, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4}, {0, 1, 2, 3, 0, 1, 2, 3, 1, 2, 3, 1, 2, 3, 2, 3}};
    public static final int[] cwl = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 3, 2, 0};
    private SBI[] vyf;
    public static final float[] bnf = new float[]{1.0f, 0.70710677f, 0.5f, 0.35355338f, 0.25f, 0.17677669f, 0.125f, 0.088388346f, 0.0625f, 0.044194173f, 0.03125f, 0.022097087f, 0.015625f, 0.011048543f, 0.0078125f, 0.0055242716f, 0.00390625f, 0.0027621358f, 0.001953125f, 0.0013810679f, 9.765625E-4f, 6.9053395E-4f, 4.8828125E-4f, 3.4526698E-4f, 2.4414062E-4f, 1.7263349E-4f, 1.2207031E-4f, 8.6316744E-5f, 6.1035156E-5f, 4.3158372E-5f, 3.0517578E-5f, 2.1579186E-5f, 1.5258789E-5f, 1.0789593E-5f, 7.6293945E-6f, 5.3947965E-6f, 3.8146973E-6f, 2.6973983E-6f, 1.9073486E-6f, 1.3486991E-6f, 9.536743E-7f, 6.7434956E-7f, 4.7683716E-7f, 3.3717478E-7f, 2.3841858E-7f, 1.6858739E-7f, 1.1920929E-7f, 8.4293696E-8f, 5.9604645E-8f, 4.2146848E-8f, 2.9802322E-8f, 2.1073424E-8f, 1.4901161E-8f, 1.0536712E-8f, 7.450581E-9f, 5.268356E-9f, 3.7252903E-9f, 2.634178E-9f, 1.8626451E-9f, 1.317089E-9f, 9.313226E-10f, 6.585445E-10f, 4.656613E-10f, 3.2927225E-10f};
    public static final float[] wkq = LayerIIIDecoder.ogb();
    public static final float[][] dss = new float[][]{{1.0f, 0.8408964f, 0.70710677f, 0.59460354f, 0.5f, 0.4204482f, 0.35355338f, 0.29730177f, 0.25f, 0.2102241f, 0.17677669f, 0.14865088f, 0.125f, 0.10511205f, 0.088388346f, 0.07432544f, 0.0625f, 0.052556027f, 0.044194173f, 0.03716272f, 0.03125f, 0.026278013f, 0.022097087f, 0.01858136f, 0.015625f, 0.013139007f, 0.011048543f, 0.00929068f, 0.0078125f, 0.0065695033f, 0.0055242716f, 0.00464534f}, {1.0f, 0.70710677f, 0.5f, 0.35355338f, 0.25f, 0.17677669f, 0.125f, 0.088388346f, 0.0625f, 0.044194173f, 0.03125f, 0.022097087f, 0.015625f, 0.011048543f, 0.0078125f, 0.0055242716f, 0.00390625f, 0.0027621358f, 0.001953125f, 0.0013810679f, 9.765625E-4f, 6.9053395E-4f, 4.8828125E-4f, 3.4526698E-4f, 2.4414062E-4f, 1.7263349E-4f, 1.2207031E-4f, 8.6316744E-5f, 6.1035156E-5f, 4.3158372E-5f, 3.0517578E-5f, 2.1579186E-5f}};
    public static final float[] knh = new float[]{0.0f, 0.2679492f, 0.57735026f, 1.0f, 1.7320508f, 3.732051f, 1.0E11f, -3.732051f, -1.7320508f, -1.0f, -0.57735026f, -0.2679492f, 0.0f, 0.2679492f, 0.57735026f, 1.0f};
    private static int[][] omw;
    private static final float[] oty;
    private static final float[] omm;
    public static final float[][] yfg;
    public SlenTable vxqh;
    public static final int[][][] rqa;

    public LayerIIIDecoder(Bitstream stream0, Header header0, SynthesisFilter filtera, SynthesisFilter filterb, Obuffer buffer0, int which_ch0) {
        HuffmanTables.nn();
        this.cmh = new int[580];
        this.zva = new float[2][32][18];
        this.pybz = new float[2][32][18];
        this.gmk = new float[576];
        this.tkk = new float[2][576];
        this.une = new float[2][576];
        this.ykf = new int[2];
        this.qff = new ScalefacBuffer[2];
        this.qff[0] = new ScalefacBuffer();
        this.qff[1] = new ScalefacBuffer();
        this.mil = this.qff;
        this.vyf = new SBI[9];
        int[] l0 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
        int[] s0 = new int[]{0, 4, 8, 12, 18, 24, 32, 42, 56, 74, 100, 132, 174, 192};
        int[] l1 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 114, 136, 162, 194, 232, 278, 330, 394, 464, 540, 576};
        int[] s1 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 136, 180, 192};
        int[] l2 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
        int[] s2 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 134, 174, 192};
        int[] l3 = new int[]{0, 4, 8, 12, 16, 20, 24, 30, 36, 44, 52, 62, 74, 90, 110, 134, 162, 196, 238, 288, 342, 418, 576};
        int[] s3 = new int[]{0, 4, 8, 12, 16, 22, 30, 40, 52, 66, 84, 106, 136, 192};
        int[] l4 = new int[]{0, 4, 8, 12, 16, 20, 24, 30, 36, 42, 50, 60, 72, 88, 106, 128, 156, 190, 230, 276, 330, 384, 576};
        int[] s4 = new int[]{0, 4, 8, 12, 16, 22, 28, 38, 50, 64, 80, 100, 126, 192};
        int[] l5 = new int[]{0, 4, 8, 12, 16, 20, 24, 30, 36, 44, 54, 66, 82, 102, 126, 156, 194, 240, 296, 364, 448, 550, 576};
        int[] s5 = new int[]{0, 4, 8, 12, 16, 22, 30, 42, 58, 78, 104, 138, 180, 192};
        int[] l6 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
        int[] s6 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 134, 174, 192};
        int[] l7 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
        int[] s7 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 134, 174, 192};
        int[] l8 = new int[]{0, 12, 24, 36, 48, 60, 72, 88, 108, 132, 160, 192, 232, 280, 336, 400, 476, 566, 568, 570, 572, 574, 576};
        int[] s8 = new int[]{0, 8, 16, 24, 36, 52, 72, 96, 124, 160, 162, 164, 166, 192};
        this.vyf[0] = new SBI(l0, s0);
        this.vyf[1] = new SBI(l1, s1);
        this.vyf[2] = new SBI(l2, s2);
        this.vyf[3] = new SBI(l3, s3);
        this.vyf[4] = new SBI(l4, s4);
        this.vyf[5] = new SBI(l5, s5);
        this.vyf[6] = new SBI(l6, s6);
        this.vyf[7] = new SBI(l7, s7);
        this.vyf[8] = new SBI(l8, s8);
        if (omw == null) {
            omw = new int[9][];
            for (int i = 0; i < 9; ++i) {
                LayerIIIDecoder.omw[i] = LayerIIIDecoder.eiy(this.vyf[i].kpz);
            }
        }
        int[] ll0 = new int[]{0, 6, 11, 16, 21};
        int[] ss0 = new int[]{0, 6, 12};
        this.vxqh = new SlenTable(this, ll0, ss0);
        this.lle = new int[54];
        this.azr = stream0;
        this.zvf = header0;
        this.pcs = filtera;
        this.xqf = filterb;
        this.jmh = buffer0;
        this.pcl = which_ch0;
        this.ozr = 0;
        this.ij = this.zvf.pol() == 3 ? 1 : 2;
        this.yhd = this.zvf.yvq() == 1 ? 2 : 1;
        this.tlu = this.zvf.kuq() + (this.zvf.yvq() == 1 ? 3 : (this.zvf.yvq() == 2 ? 6 : 0));
        if (this.ij == 2) {
            switch (this.pcl) {
                default: {
                    this.llm = 0;
                    this.gfu = 1;
                    break;
                }
                case 1: 
                case 3: {
                    this.gfu = 0;
                    this.llm = 0;
                    break;
                }
                case 2: {
                    this.gfu = 1;
                    this.llm = 1;
                    break;
                }
            }
        } else {
            this.gfu = 0;
            this.llm = 0;
        }
        for (int ch = 0; ch < 2; ++ch) {
            for (int j = 0; j < 576; ++j) {
                this.tkk[ch][j] = 0.0f;
            }
        }
        this.ykf[1] = 576;
        this.ykf[0] = 576;
        this.qma = new BitBuffer();
        this.bqy = new GrInfo();
    }

    public void zmu() {
        this.ozr = 0;
        for (int ch = 0; ch < 2; ++ch) {
            for (int j = 0; j < 576; ++j) {
                this.tkk[ch][j] = 0.0f;
            }
        }
        this.qma = new BitBuffer();
    }

    @Override
    public void decodeFrame() {
        this.kby();
    }

    public void kby() {
        int nSlots = this.zvf.it();
        this.mbj();
        for (int i = 0; i < nSlots; ++i) {
            this.qma.gzm(this.azr.um(8));
        }
        int main_data_end = this.qma.ugx() >>> 3;
        int flush_main = this.qma.ugx() & 7;
        if (flush_main != 0) {
            this.qma.bz(8 - flush_main);
            ++main_data_end;
        }
        int bytes_to_discard = this.ozr - main_data_end - this.bqy.i;
        this.ozr += nSlots;
        if (bytes_to_discard >= 0) {
            if (main_data_end > 4096) {
                this.ozr -= 4096;
                this.qma.pm(4096);
            }
            while (bytes_to_discard > 0) {
                this.qma.bz(8);
                --bytes_to_discard;
            }
            for (int gr = 0; gr < this.yhd; ++gr) {
                for (int ch = 0; ch < this.ij; ++ch) {
                    this.bwb = this.qma.ugx();
                    if (this.zvf.yvq() == 1) {
                        this.pnw(ch, gr);
                    } else {
                        this.nrp(ch, gr);
                    }
                    this.kcd(ch, gr);
                    this.jmq(this.zva[ch], ch, gr);
                }
                this.pvp(gr);
                if (this.pcl == 3 && this.ij > 1) {
                    this.txo();
                }
                for (int var11 = this.llm; var11 <= this.gfu; ++var11) {
                    int sb;
                    int ss;
                    this.wh(this.pybz[var11], var11, gr);
                    this.or(var11, gr);
                    this.ev(var11, gr);
                    for (int sb18 = 18; sb18 < 576; sb18 += 36) {
                        for (int ss2 = 1; ss2 < 18; ss2 += 2) {
                            this.gmk[sb18 + ss2] = -this.gmk[sb18 + ss2];
                        }
                    }
                    if (var11 != 0 && this.pcl != 2) {
                        for (ss = 0; ss < 18; ++ss) {
                            sb = 0;
                            for (int var16 = 0; var16 < 576; var16 += 18) {
                                this.krh[sb] = this.gmk[var16 + ss];
                                ++sb;
                            }
                            this.xqf.cfgj(this.krh);
                            this.xqf.ife(this.jmh);
                        }
                        continue;
                    }
                    for (ss = 0; ss < 18; ++ss) {
                        sb = 0;
                        for (int var15 = 0; var15 < 576; var15 += 18) {
                            this.fyc[sb] = this.gmk[var15 + ss];
                            ++sb;
                        }
                        this.pcs.cfgj(this.fyc);
                        this.pcs.ife(this.jmh);
                    }
                }
            }
            ++this.nnk;
            this.jmh.write_buffer(1);
        }
    }

    private boolean mbj() {
        if (this.zvf.yvq() == 1) {
            this.bqy.i = this.azr.um(9);
            this.bqy.mw = this.ij == 1 ? this.azr.um(5) : this.azr.um(3);
            for (int ch = 0; ch < this.ij; ++ch) {
                this.bqy.t[ch].yki[0] = this.azr.um(1);
                this.bqy.t[ch].yki[1] = this.azr.um(1);
                this.bqy.t[ch].yki[2] = this.azr.um(1);
                this.bqy.t[ch].yki[3] = this.azr.um(1);
            }
            for (int gr = 0; gr < 2; ++gr) {
                for (int var3 = 0; var3 < this.ij; ++var3) {
                    this.bqy.t[var3].nt[gr].ji = this.azr.um(12);
                    this.bqy.t[var3].nt[gr].hmh = this.azr.um(9);
                    this.bqy.t[var3].nt[gr].ihm = this.azr.um(8);
                    this.bqy.t[var3].nt[gr].blt = this.azr.um(4);
                    this.bqy.t[var3].nt[gr].nty = this.azr.um(1);
                    if (this.bqy.t[var3].nt[gr].nty != 0) {
                        this.bqy.t[var3].nt[gr].gmd = this.azr.um(2);
                        this.bqy.t[var3].nt[gr].fj = this.azr.um(1);
                        this.bqy.t[var3].nt[gr].hg[0] = this.azr.um(5);
                        this.bqy.t[var3].nt[gr].hg[1] = this.azr.um(5);
                        this.bqy.t[var3].nt[gr].eg[0] = this.azr.um(3);
                        this.bqy.t[var3].nt[gr].eg[1] = this.azr.um(3);
                        this.bqy.t[var3].nt[gr].eg[2] = this.azr.um(3);
                        if (this.bqy.t[var3].nt[gr].gmd == 0) {
                            return false;
                        }
                        this.bqy.t[var3].nt[gr].cil = this.bqy.t[var3].nt[gr].gmd == 2 && this.bqy.t[var3].nt[gr].fj == 0 ? 8 : 7;
                        this.bqy.t[var3].nt[gr].ntq = 20 - this.bqy.t[var3].nt[gr].cil;
                    } else {
                        this.bqy.t[var3].nt[gr].hg[0] = this.azr.um(5);
                        this.bqy.t[var3].nt[gr].hg[1] = this.azr.um(5);
                        this.bqy.t[var3].nt[gr].hg[2] = this.azr.um(5);
                        this.bqy.t[var3].nt[gr].cil = this.azr.um(4);
                        this.bqy.t[var3].nt[gr].ntq = this.azr.um(3);
                        this.bqy.t[var3].nt[gr].gmd = 0;
                    }
                    this.bqy.t[var3].nt[gr].iiq = this.azr.um(1);
                    this.bqy.t[var3].nt[gr].un = this.azr.um(1);
                    this.bqy.t[var3].nt[gr].ik = this.azr.um(1);
                }
            }
        } else {
            this.bqy.i = this.azr.um(8);
            this.bqy.mw = this.ij == 1 ? this.azr.um(1) : this.azr.um(2);
            for (int ch = 0; ch < this.ij; ++ch) {
                this.bqy.t[ch].nt[0].ji = this.azr.um(12);
                this.bqy.t[ch].nt[0].hmh = this.azr.um(9);
                this.bqy.t[ch].nt[0].ihm = this.azr.um(8);
                this.bqy.t[ch].nt[0].blt = this.azr.um(9);
                this.bqy.t[ch].nt[0].nty = this.azr.um(1);
                if (this.bqy.t[ch].nt[0].nty != 0) {
                    this.bqy.t[ch].nt[0].gmd = this.azr.um(2);
                    this.bqy.t[ch].nt[0].fj = this.azr.um(1);
                    this.bqy.t[ch].nt[0].hg[0] = this.azr.um(5);
                    this.bqy.t[ch].nt[0].hg[1] = this.azr.um(5);
                    this.bqy.t[ch].nt[0].eg[0] = this.azr.um(3);
                    this.bqy.t[ch].nt[0].eg[1] = this.azr.um(3);
                    this.bqy.t[ch].nt[0].eg[2] = this.azr.um(3);
                    if (this.bqy.t[ch].nt[0].gmd == 0) {
                        return false;
                    }
                    if (this.bqy.t[ch].nt[0].gmd == 2 && this.bqy.t[ch].nt[0].fj == 0) {
                        this.bqy.t[ch].nt[0].cil = 8;
                    } else {
                        this.bqy.t[ch].nt[0].cil = 7;
                        this.bqy.t[ch].nt[0].ntq = 20 - this.bqy.t[ch].nt[0].cil;
                    }
                } else {
                    this.bqy.t[ch].nt[0].hg[0] = this.azr.um(5);
                    this.bqy.t[ch].nt[0].hg[1] = this.azr.um(5);
                    this.bqy.t[ch].nt[0].hg[2] = this.azr.um(5);
                    this.bqy.t[ch].nt[0].cil = this.azr.um(4);
                    this.bqy.t[ch].nt[0].ntq = this.azr.um(3);
                    this.bqy.t[ch].nt[0].gmd = 0;
                }
                this.bqy.t[ch].nt[0].un = this.azr.um(1);
                this.bqy.t[ch].nt[0].ik = this.azr.um(1);
            }
        }
        return true;
    }

    private void pnw(int ch, int gr) {
        ScalefacData gr_info = this.bqy.t[ch].nt[gr];
        int scale_comp = gr_info.blt;
        int length0 = bpm[0][scale_comp];
        int length1 = bpm[1][scale_comp];
        if (gr_info.nty != 0 && gr_info.gmd == 2) {
            if (gr_info.fj != 0) {
                int window;
                for (int sfb = 0; sfb < 8; ++sfb) {
                    this.mil[ch].ca[sfb] = this.qma.bz(bpm[0][gr_info.blt]);
                }
                for (int var9 = 3; var9 < 6; ++var9) {
                    for (window = 0; window < 3; ++window) {
                        this.mil[ch].grk[window][var9] = this.qma.bz(bpm[0][gr_info.blt]);
                    }
                }
                for (int var10 = 6; var10 < 12; ++var10) {
                    for (window = 0; window < 3; ++window) {
                        this.mil[ch].grk[window][var10] = this.qma.bz(bpm[1][gr_info.blt]);
                    }
                }
                int var11 = 12;
                for (window = 0; window < 3; ++window) {
                    this.mil[ch].grk[window][var11] = 0;
                }
            } else {
                this.mil[ch].grk[0][0] = this.qma.bz(length0);
                this.mil[ch].grk[1][0] = this.qma.bz(length0);
                this.mil[ch].grk[2][0] = this.qma.bz(length0);
                this.mil[ch].grk[0][1] = this.qma.bz(length0);
                this.mil[ch].grk[1][1] = this.qma.bz(length0);
                this.mil[ch].grk[2][1] = this.qma.bz(length0);
                this.mil[ch].grk[0][2] = this.qma.bz(length0);
                this.mil[ch].grk[1][2] = this.qma.bz(length0);
                this.mil[ch].grk[2][2] = this.qma.bz(length0);
                this.mil[ch].grk[0][3] = this.qma.bz(length0);
                this.mil[ch].grk[1][3] = this.qma.bz(length0);
                this.mil[ch].grk[2][3] = this.qma.bz(length0);
                this.mil[ch].grk[0][4] = this.qma.bz(length0);
                this.mil[ch].grk[1][4] = this.qma.bz(length0);
                this.mil[ch].grk[2][4] = this.qma.bz(length0);
                this.mil[ch].grk[0][5] = this.qma.bz(length0);
                this.mil[ch].grk[1][5] = this.qma.bz(length0);
                this.mil[ch].grk[2][5] = this.qma.bz(length0);
                this.mil[ch].grk[0][6] = this.qma.bz(length1);
                this.mil[ch].grk[1][6] = this.qma.bz(length1);
                this.mil[ch].grk[2][6] = this.qma.bz(length1);
                this.mil[ch].grk[0][7] = this.qma.bz(length1);
                this.mil[ch].grk[1][7] = this.qma.bz(length1);
                this.mil[ch].grk[2][7] = this.qma.bz(length1);
                this.mil[ch].grk[0][8] = this.qma.bz(length1);
                this.mil[ch].grk[1][8] = this.qma.bz(length1);
                this.mil[ch].grk[2][8] = this.qma.bz(length1);
                this.mil[ch].grk[0][9] = this.qma.bz(length1);
                this.mil[ch].grk[1][9] = this.qma.bz(length1);
                this.mil[ch].grk[2][9] = this.qma.bz(length1);
                this.mil[ch].grk[0][10] = this.qma.bz(length1);
                this.mil[ch].grk[1][10] = this.qma.bz(length1);
                this.mil[ch].grk[2][10] = this.qma.bz(length1);
                this.mil[ch].grk[0][11] = this.qma.bz(length1);
                this.mil[ch].grk[1][11] = this.qma.bz(length1);
                this.mil[ch].grk[2][11] = this.qma.bz(length1);
                this.mil[ch].grk[0][12] = 0;
                this.mil[ch].grk[1][12] = 0;
                this.mil[ch].grk[2][12] = 0;
            }
        } else {
            if (this.bqy.t[ch].yki[0] == 0 || gr == 0) {
                this.mil[ch].ca[0] = this.qma.bz(length0);
                this.mil[ch].ca[1] = this.qma.bz(length0);
                this.mil[ch].ca[2] = this.qma.bz(length0);
                this.mil[ch].ca[3] = this.qma.bz(length0);
                this.mil[ch].ca[4] = this.qma.bz(length0);
                this.mil[ch].ca[5] = this.qma.bz(length0);
            }
            if (this.bqy.t[ch].yki[1] == 0 || gr == 0) {
                this.mil[ch].ca[6] = this.qma.bz(length0);
                this.mil[ch].ca[7] = this.qma.bz(length0);
                this.mil[ch].ca[8] = this.qma.bz(length0);
                this.mil[ch].ca[9] = this.qma.bz(length0);
                this.mil[ch].ca[10] = this.qma.bz(length0);
            }
            if (this.bqy.t[ch].yki[2] == 0 || gr == 0) {
                this.mil[ch].ca[11] = this.qma.bz(length1);
                this.mil[ch].ca[12] = this.qma.bz(length1);
                this.mil[ch].ca[13] = this.qma.bz(length1);
                this.mil[ch].ca[14] = this.qma.bz(length1);
                this.mil[ch].ca[15] = this.qma.bz(length1);
            }
            if (this.bqy.t[ch].yki[3] == 0 || gr == 0) {
                this.mil[ch].ca[16] = this.qma.bz(length1);
                this.mil[ch].ca[17] = this.qma.bz(length1);
                this.mil[ch].ca[18] = this.qma.bz(length1);
                this.mil[ch].ca[19] = this.qma.bz(length1);
                this.mil[ch].ca[20] = this.qma.bz(length1);
            }
            this.mil[ch].ca[21] = 0;
            this.mil[ch].ca[22] = 0;
        }
    }

    private void ncom(int ch, int gr) {
        int mode_ext = this.zvf.lmx();
        int blocknumber = 0;
        ScalefacData gr_info = this.bqy.t[ch].nt[gr];
        int scalefac_comp = gr_info.blt;
        int blocktypenumber = gr_info.gmd == 2 ? (gr_info.fj == 0 ? 1 : (gr_info.fj == 1 ? 2 : 0)) : 0;
        if (mode_ext != 1 && mode_ext != 3 || ch != 1) {
            if (scalefac_comp < 400) {
                this.mii[0] = (scalefac_comp >>> 4) / 5;
                this.mii[1] = (scalefac_comp >>> 4) % 5;
                this.mii[2] = (scalefac_comp & 0xF) >>> 2;
                this.mii[3] = scalefac_comp & 3;
                this.bqy.t[ch].nt[gr].iiq = 0;
                blocknumber = 0;
            } else if (scalefac_comp < 500) {
                this.mii[0] = (scalefac_comp - 400 >>> 2) / 5;
                this.mii[1] = (scalefac_comp - 400 >>> 2) % 5;
                this.mii[2] = scalefac_comp - 400 & 3;
                this.mii[3] = 0;
                this.bqy.t[ch].nt[gr].iiq = 0;
                blocknumber = 1;
            } else if (scalefac_comp < 512) {
                this.mii[0] = (scalefac_comp - 500) / 3;
                this.mii[1] = (scalefac_comp - 500) % 3;
                this.mii[2] = 0;
                this.mii[3] = 0;
                this.bqy.t[ch].nt[gr].iiq = 1;
                blocknumber = 2;
            }
        }
        if ((mode_ext == 1 || mode_ext == 3) && ch == 1) {
            int int_scalefac_comp = scalefac_comp >>> 1;
            if (int_scalefac_comp < 180) {
                this.mii[0] = int_scalefac_comp / 36;
                this.mii[1] = int_scalefac_comp % 36 / 6;
                this.mii[2] = int_scalefac_comp % 36 % 6;
                this.mii[3] = 0;
                this.bqy.t[ch].nt[gr].iiq = 0;
                blocknumber = 3;
            } else if (int_scalefac_comp < 244) {
                this.mii[0] = (int_scalefac_comp - 180 & 0x3F) >>> 4;
                this.mii[1] = (int_scalefac_comp - 180 & 0xF) >>> 2;
                this.mii[2] = int_scalefac_comp - 180 & 3;
                this.mii[3] = 0;
                this.bqy.t[ch].nt[gr].iiq = 0;
                blocknumber = 4;
            } else if (int_scalefac_comp < 255) {
                this.mii[0] = (int_scalefac_comp - 244) / 3;
                this.mii[1] = (int_scalefac_comp - 244) % 3;
                this.mii[2] = 0;
                this.mii[3] = 0;
                this.bqy.t[ch].nt[gr].iiq = 0;
                blocknumber = 5;
            }
        }
        for (int x = 0; x < 45; ++x) {
            this.lle[x] = 0;
        }
        int m = 0;
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < rqa[blocknumber][blocktypenumber][i]; ++j) {
                this.lle[m] = this.mii[i] == 0 ? 0 : this.qma.bz(this.mii[i]);
                ++m;
            }
        }
    }

    private void nrp(int ch, int gr) {
        int m = 0;
        ScalefacData gr_info = this.bqy.t[ch].nt[gr];
        this.ncom(ch, gr);
        if (gr_info.nty == 0 || gr_info.gmd != 2) {
            for (int sfb = 0; sfb < 21; ++sfb) {
                this.mil[ch].ca[sfb] = this.lle[m];
                ++m;
            }
            this.mil[ch].ca[21] = 0;
            this.mil[ch].ca[22] = 0;
        } else if (gr_info.fj != 0) {
            for (int sfb = 0; sfb < 8; ++sfb) {
                this.mil[ch].ca[sfb] = this.lle[m];
                ++m;
            }
            for (int var7 = 3; var7 < 12; ++var7) {
                for (int window = 0; window < 3; ++window) {
                    this.mil[ch].grk[window][var7] = this.lle[m];
                    ++m;
                }
            }
            for (int window = 0; window < 3; ++window) {
                this.mil[ch].grk[window][12] = 0;
            }
        } else {
            for (int sfb = 0; sfb < 12; ++sfb) {
                for (int window = 0; window < 3; ++window) {
                    this.mil[ch].grk[window][sfb] = this.lle[m];
                    ++m;
                }
            }
            for (int window = 0; window < 3; ++window) {
                this.mil[ch].grk[window][12] = 0;
            }
        }
    }

    private void kcd(int ch, int gr) {
        int region2Start;
        int region1Start;
        this.iwx[0] = 0;
        this.wut[0] = 0;
        this.itf[0] = 0;
        this.wrqc[0] = 0;
        int part2_3_end = this.bwb + this.bqy.t[ch].nt[gr].ji;
        if (this.bqy.t[ch].nt[gr].nty != 0 && this.bqy.t[ch].nt[gr].gmd == 2) {
            region1Start = this.tlu == 8 ? 72 : 36;
            region2Start = 576;
        } else {
            int buf = this.bqy.t[ch].nt[gr].cil + 1;
            int buf1 = buf + this.bqy.t[ch].nt[gr].ntq + 1;
            if (buf1 > this.vyf[this.tlu].ca.length - 1) {
                buf1 = this.vyf[this.tlu].ca.length - 1;
            }
            region1Start = this.vyf[this.tlu].ca[buf];
            region2Start = this.vyf[this.tlu].ca[buf1];
        }
        int index = 0;
        for (int i = 0; i < this.bqy.t[ch].nt[gr].hmh << 1; i += 2) {
            HuffmanTables h = i < region1Start ? HuffmanTables.nze[this.bqy.t[ch].nt[gr].hg[0]] : (i < region2Start ? HuffmanTables.nze[this.bqy.t[ch].nt[gr].hg[1]] : HuffmanTables.nze[this.bqy.t[ch].nt[gr].hg[2]]);
            HuffmanTables.tf(h, this.iwx, this.wut, this.itf, this.wrqc, this.qma);
            this.cmh[index++] = this.iwx[0];
            this.cmh[index++] = this.wut[0];
            this.emo = this.emo + this.iwx[0] + this.wut[0];
        }
        HuffmanTables h = HuffmanTables.nze[this.bqy.t[ch].nt[gr].ik + 32];
        int num_bits = this.qma.ugx();
        while (num_bits < part2_3_end && index < 576) {
            HuffmanTables.tf(h, this.iwx, this.wut, this.itf, this.wrqc, this.qma);
            this.cmh[index++] = this.itf[0];
            this.cmh[index++] = this.wrqc[0];
            this.cmh[index++] = this.iwx[0];
            this.cmh[index++] = this.wut[0];
            this.emo = this.emo + this.itf[0] + this.wrqc[0] + this.iwx[0] + this.wut[0];
            num_bits = this.qma.ugx();
        }
        if (num_bits > part2_3_end) {
            this.qma.xqs(num_bits - part2_3_end);
            index -= 4;
        }
        if ((num_bits = this.qma.ugx()) < part2_3_end) {
            this.qma.bz(part2_3_end - num_bits);
        }
        this.ykf[ch] = index < 576 ? index : 576;
        if (index < 0) {
            index = 0;
        }
        while (index < 576) {
            this.cmh[index] = 0;
            ++index;
        }
    }

    private void cay(int is_pos, int io_type, int i) {
        if (is_pos == 0) {
            this.une[0][i] = 1.0f;
            this.une[1][i] = 1.0f;
        } else if ((is_pos & 1) != 0) {
            this.une[0][i] = dss[io_type][is_pos + 1 >>> 1];
            this.une[1][i] = 1.0f;
        } else {
            this.une[0][i] = 1.0f;
            this.une[1][i] = dss[io_type][is_pos >>> 1];
        }
    }

    private void jmq(float[][] xr, int ch, int gr) {
        int quotien;
        int reste;
        int next_cb_boundary;
        ScalefacData gr_info = this.bqy.t[ch].nt[gr];
        int cb = 0;
        int cb_begin = 0;
        int cb_width = 0;
        int index = 0;
        float[][] xr_1d = xr;
        if (gr_info.nty == 0 || gr_info.gmd != 2) {
            next_cb_boundary = this.vyf[this.tlu].ca[1];
        } else if (gr_info.fj != 0) {
            next_cb_boundary = this.vyf[this.tlu].ca[1];
        } else {
            cb_width = this.vyf[this.tlu].kpz[1];
            next_cb_boundary = (cb_width << 2) - cb_width;
            cb_begin = 0;
        }
        float g_gain = (float)Math.pow(2.0, 0.25 * ((double)gr_info.ihm - 210.0));
        for (int j = 0; j < this.ykf[ch]; ++j) {
            reste = j % 18;
            quotien = (j - reste) / 18;
            if (this.cmh[j] == 0) {
                xr_1d[quotien][reste] = 0.0f;
                continue;
            }
            int abv = this.cmh[j];
            if (abv < wkq.length) {
                if (this.cmh[j] > 0) {
                    xr_1d[quotien][reste] = g_gain * wkq[abv];
                    continue;
                }
                if (-abv < wkq.length) {
                    xr_1d[quotien][reste] = -g_gain * wkq[-abv];
                    continue;
                }
                xr_1d[quotien][reste] = -g_gain * (float)Math.pow(-abv, 1.3333333333333333);
                continue;
            }
            xr_1d[quotien][reste] = this.cmh[j] > 0 ? g_gain * (float)Math.pow(abv, 1.3333333333333333) : -g_gain * (float)Math.pow(-abv, 1.3333333333333333);
        }
        for (int var23 = 0; var23 < this.ykf[ch]; ++var23) {
            reste = var23 % 18;
            quotien = (var23 - reste) / 18;
            if (index == next_cb_boundary) {
                if (gr_info.nty == 0 || gr_info.gmd != 2) {
                    next_cb_boundary = this.vyf[this.tlu].ca[++cb + 1];
                } else if (gr_info.fj != 0) {
                    if (index == this.vyf[this.tlu].ca[8]) {
                        next_cb_boundary = this.vyf[this.tlu].kpz[4];
                        next_cb_boundary = (next_cb_boundary << 2) - next_cb_boundary;
                        cb = 3;
                        cb_width = this.vyf[this.tlu].kpz[4] - this.vyf[this.tlu].kpz[3];
                        cb_begin = this.vyf[this.tlu].kpz[3];
                        cb_begin = (cb_begin << 2) - cb_begin;
                    } else if (index < this.vyf[this.tlu].ca[8]) {
                        next_cb_boundary = this.vyf[this.tlu].ca[++cb + 1];
                    } else {
                        next_cb_boundary = this.vyf[this.tlu].kpz[++cb + 1];
                        next_cb_boundary = (next_cb_boundary << 2) - next_cb_boundary;
                        cb_begin = this.vyf[this.tlu].kpz[cb];
                        cb_width = this.vyf[this.tlu].kpz[cb + 1] - cb_begin;
                        cb_begin = (cb_begin << 2) - cb_begin;
                    }
                } else {
                    next_cb_boundary = this.vyf[this.tlu].kpz[++cb + 1];
                    next_cb_boundary = (next_cb_boundary << 2) - next_cb_boundary;
                    cb_begin = this.vyf[this.tlu].kpz[cb];
                    cb_width = this.vyf[this.tlu].kpz[cb + 1] - cb_begin;
                    cb_begin = (cb_begin << 2) - cb_begin;
                }
            }
            if (gr_info.nty == 0 || (gr_info.gmd != 2 || gr_info.fj != 0) && (gr_info.gmd != 2 || gr_info.fj == 0 || var23 < 36)) {
                int idx = this.mil[ch].ca[cb];
                if (gr_info.iiq != 0) {
                    idx += cwl[cb];
                }
                xr_1d[quotien][reste] = xr_1d[quotien][reste] * bnf[idx <<= gr_info.un];
            } else {
                int t_index = (index - cb_begin) / cb_width;
                int idx = this.mil[ch].grk[t_index][cb] << gr_info.un;
                xr_1d[quotien][reste] = xr_1d[quotien][reste] * bnf[idx += gr_info.eg[t_index] << 2];
            }
            ++index;
        }
        for (int var24 = this.ykf[ch]; var24 < 576; ++var24) {
            reste = var24 % 18;
            quotien = (var24 - reste) / 18;
            if (reste < 0) {
                reste = 0;
            }
            if (quotien < 0) {
                quotien = 0;
            }
            xr_1d[quotien][reste] = 0.0f;
        }
    }

    private void wh(float[][] xr, int ch, int gr) {
        ScalefacData gr_info = this.bqy.t[ch].nt[gr];
        float[][] xr_1d = xr;
        if (gr_info.nty != 0 && gr_info.gmd == 2) {
            for (int index = 0; index < 576; ++index) {
                this.gmk[index] = 0.0f;
            }
            if (gr_info.fj != 0) {
                for (int var18 = 0; var18 < 36; ++var18) {
                    int reste = var18 % 18;
                    int quotien = (var18 - reste) / 18;
                    this.gmk[var18] = xr_1d[quotien][reste];
                }
                for (int sfb = 3; sfb < 13; ++sfb) {
                    int sfb_start = this.vyf[this.tlu].kpz[sfb];
                    int sfb_lines = this.vyf[this.tlu].kpz[sfb + 1] - sfb_start;
                    int sfb_start3 = (sfb_start << 2) - sfb_start;
                    int freq = 0;
                    int freq3 = 0;
                    while (freq < sfb_lines) {
                        int src_line = sfb_start3 + freq;
                        int des_line = sfb_start3 + freq3;
                        int reste = src_line % 18;
                        int quotien = (src_line - reste) / 18;
                        this.gmk[des_line] = xr_1d[quotien][reste];
                        reste = (src_line += sfb_lines) % 18;
                        quotien = (src_line - reste) / 18;
                        this.gmk[++des_line] = xr_1d[quotien][reste];
                        reste = (src_line += sfb_lines) % 18;
                        quotien = (src_line - reste) / 18;
                        this.gmk[++des_line] = xr_1d[quotien][reste];
                        ++freq;
                        freq3 += 3;
                    }
                }
            } else {
                for (int var19 = 0; var19 < 576; ++var19) {
                    int j = omw[this.tlu][var19];
                    int reste = j % 18;
                    int quotien = (j - reste) / 18;
                    this.gmk[var19] = xr_1d[quotien][reste];
                }
            }
        } else {
            for (int index = 0; index < 576; ++index) {
                int reste = index % 18;
                int quotien = (index - reste) / 18;
                this.gmk[index] = xr_1d[quotien][reste];
            }
        }
    }

    private void pvp(int gr) {
        if (this.ij == 1) {
            for (int sb = 0; sb < 32; ++sb) {
                for (int ss = 0; ss < 18; ss += 3) {
                    this.pybz[0][sb][ss] = this.zva[0][sb][ss];
                    this.pybz[0][sb][ss + 1] = this.zva[0][sb][ss + 1];
                    this.pybz[0][sb][ss + 2] = this.zva[0][sb][ss + 2];
                }
            }
        } else {
            int ss;
            ScalefacData gr_info = this.bqy.t[0].nt[gr];
            int mode_ext = this.zvf.lmx();
            boolean ms_stereo = this.zvf.pol() == 1 && (mode_ext & 2) != 0;
            boolean i_stereo = this.zvf.pol() == 1 && (mode_ext & 1) != 0;
            boolean lsf = this.zvf.yvq() == 0 || this.zvf.yvq() == 2;
            int io_type = gr_info.blt & 1;
            for (int i = 0; i < 576; ++i) {
                this.mmm[i] = 7;
                this.sdc[i] = 0.0f;
            }
            if (i_stereo) {
                if (gr_info.nty != 0 && gr_info.gmd == 2) {
                    if (gr_info.fj != 0) {
                        int max_sfb = 0;
                        for (int j = 0; j < 3; ++j) {
                            int sfbcnt = 2;
                            for (sfb = 12; sfb >= 3; --sfb) {
                                int var48 = this.vyf[this.tlu].kpz[sfb];
                                int lines = this.vyf[this.tlu].kpz[sfb + 1] - var48;
                                int var49 = (var48 << 2) - var48 + (j + 1) * lines - 1;
                                while (lines > 0) {
                                    if (this.zva[1][var49 / 18][var49 % 18] != 0.0f) {
                                        sfbcnt = sfb;
                                        sfb = -10;
                                        lines = -10;
                                    }
                                    --lines;
                                    --var49;
                                }
                            }
                            int var38 = sfbcnt + 1;
                            if (var38 > max_sfb) {
                                max_sfb = var38;
                            }
                            while (var38 < 12) {
                                int sb;
                                int temp = this.vyf[this.tlu].kpz[var38];
                                int var50 = (temp << 2) - temp + j * sb;
                                for (sb = this.vyf[this.tlu].kpz[var38 + 1] - temp; sb > 0; --sb) {
                                    this.mmm[var50] = this.mil[1].grk[j][var38];
                                    if (this.mmm[var50] != 7) {
                                        if (lsf) {
                                            this.cay(this.mmm[var50], io_type, var50);
                                        } else {
                                            this.sdc[var50] = knh[this.mmm[var50]];
                                        }
                                    }
                                    ++var50;
                                }
                                ++var38;
                            }
                            var38 = this.vyf[this.tlu].kpz[10];
                            sb = this.vyf[this.tlu].kpz[11] - var38;
                            var38 = (var38 << 2) - var38 + j * sb;
                            int temp = this.vyf[this.tlu].kpz[11];
                            int var51 = (temp << 2) - temp + j * sb;
                            for (sb = this.vyf[this.tlu].kpz[12] - temp; sb > 0; --sb) {
                                this.mmm[var51] = this.mmm[var38];
                                if (lsf) {
                                    this.une[0][var51] = this.une[0][var38];
                                    this.une[1][var51] = this.une[1][var38];
                                } else {
                                    this.sdc[var51] = this.sdc[var38];
                                }
                                ++var51;
                            }
                        }
                        if (max_sfb <= 3) {
                            int var52 = 2;
                            ss = 17;
                            int sb = -1;
                            while (var52 >= 0) {
                                if (this.zva[1][var52][ss] != 0.0f) {
                                    sb = (var52 << 4) + (var52 << 1) + ss;
                                    var52 = -1;
                                    continue;
                                }
                                if (--ss >= 0) continue;
                                --var52;
                                ss = 17;
                            }
                            var52 = 0;
                            while (this.vyf[this.tlu].ca[var52] <= sb) {
                                ++var52;
                            }
                            int sfb = var52;
                            var52 = this.vyf[this.tlu].ca[var52];
                            while (sfb < 8) {
                                for (int var28 = this.vyf[this.tlu].ca[sfb + 1] - this.vyf[this.tlu].ca[sfb]; var28 > 0; --var28) {
                                    this.mmm[var52] = this.mil[1].ca[sfb];
                                    if (this.mmm[var52] != 7) {
                                        if (lsf) {
                                            this.cay(this.mmm[var52], io_type, var52);
                                        } else {
                                            this.sdc[var52] = knh[this.mmm[var52]];
                                        }
                                    }
                                    ++var52;
                                }
                                ++sfb;
                            }
                        }
                    } else {
                        for (int j = 0; j < 3; ++j) {
                            int temp;
                            int sfbcnt = -1;
                            for (int sfb = 12; sfb >= 0; --sfb) {
                                temp = this.vyf[this.tlu].kpz[sfb];
                                int lines = this.vyf[this.tlu].kpz[sfb + 1] - temp;
                                int var45 = (temp << 2) - temp + (j + 1) * lines - 1;
                                while (lines > 0) {
                                    if (this.zva[1][var45 / 18][var45 % 18] != 0.0f) {
                                        sfbcnt = sfb;
                                        sfb = -10;
                                        lines = -10;
                                    }
                                    --lines;
                                    --var45;
                                }
                            }
                            for (int var35 = sfbcnt + 1; var35 < 12; ++var35) {
                                temp = this.vyf[this.tlu].kpz[var35];
                                int var46 = (temp << 2) - temp + j * sb;
                                for (sb = this.vyf[this.tlu].kpz[var35 + 1] - temp; sb > 0; --sb) {
                                    this.mmm[var46] = this.mil[1].grk[j][var35];
                                    if (this.mmm[var46] != 7) {
                                        if (lsf) {
                                            this.cay(this.mmm[var46], io_type, var46);
                                        } else {
                                            this.sdc[var46] = knh[this.mmm[var46]];
                                        }
                                    }
                                    ++var46;
                                }
                            }
                            int temp2 = this.vyf[this.tlu].kpz[10];
                            int temp22 = this.vyf[this.tlu].kpz[11];
                            sb = temp22 - temp2;
                            int var36 = (temp2 << 2) - temp2 + j * sb;
                            int var47 = (temp22 << 2) - temp22 + j * sb;
                            for (sb = this.vyf[this.tlu].kpz[12] - temp22; sb > 0; --sb) {
                                this.mmm[var47] = this.mmm[var36];
                                if (lsf) {
                                    this.une[0][var47] = this.une[0][var36];
                                    this.une[1][var47] = this.une[1][var36];
                                } else {
                                    this.sdc[var47] = this.sdc[var36];
                                }
                                ++var47;
                            }
                        }
                    }
                } else {
                    int var42 = 31;
                    int ss2 = 17;
                    int sb = 0;
                    while (var42 >= 0) {
                        if (this.zva[1][var42][ss2] != 0.0f) {
                            sb = (var42 << 4) + (var42 << 1) + ss2;
                            var42 = -1;
                            continue;
                        }
                        if (--ss2 >= 0) continue;
                        --var42;
                        ss2 = 17;
                    }
                    var42 = 0;
                    while (this.vyf[this.tlu].ca[var42] <= sb) {
                        ++var42;
                    }
                    sfb = var42;
                    var42 = this.vyf[this.tlu].ca[var42];
                    while (sfb < 21) {
                        for (int var19 = this.vyf[this.tlu].ca[sfb + 1] - this.vyf[this.tlu].ca[sfb]; var19 > 0; --var19) {
                            this.mmm[var42] = this.mil[1].ca[sfb];
                            if (this.mmm[var42] != 7) {
                                if (lsf) {
                                    this.cay(this.mmm[var42], io_type, var42);
                                } else {
                                    this.sdc[var42] = knh[this.mmm[var42]];
                                }
                            }
                            ++var42;
                        }
                        ++sfb;
                    }
                    sfb = this.vyf[this.tlu].ca[20];
                    for (int var20 = 576 - this.vyf[this.tlu].ca[21]; var20 > 0 && var42 < 576; ++var42, --var20) {
                        this.mmm[var42] = this.mmm[sfb];
                        if (lsf) {
                            this.une[0][var42] = this.une[0][sfb];
                            this.une[1][var42] = this.une[1][sfb];
                            continue;
                        }
                        this.sdc[var42] = this.sdc[sfb];
                    }
                }
            }
            int var55 = 0;
            for (int sb = 0; sb < 32; ++sb) {
                for (ss = 0; ss < 18; ++ss) {
                    if (this.mmm[var55] == 7) {
                        if (ms_stereo) {
                            this.pybz[0][sb][ss] = (this.zva[0][sb][ss] + this.zva[1][sb][ss]) * 0.70710677f;
                            this.pybz[1][sb][ss] = (this.zva[0][sb][ss] - this.zva[1][sb][ss]) * 0.70710677f;
                        } else {
                            this.pybz[0][sb][ss] = this.zva[0][sb][ss];
                            this.pybz[1][sb][ss] = this.zva[1][sb][ss];
                        }
                    } else if (i_stereo) {
                        if (lsf) {
                            this.pybz[0][sb][ss] = this.zva[0][sb][ss] * this.une[0][var55];
                            this.pybz[1][sb][ss] = this.zva[0][sb][ss] * this.une[1][var55];
                        } else {
                            this.pybz[1][sb][ss] = this.zva[0][sb][ss] / (1.0f + this.sdc[var55]);
                            this.pybz[0][sb][ss] = this.pybz[1][sb][ss] * this.sdc[var55];
                        }
                    }
                    ++var55;
                }
            }
        }
    }

    private void or(int ch, int gr) {
        ScalefacData gr_info = this.bqy.t[ch].nt[gr];
        if (gr_info.nty == 0 || gr_info.gmd != 2 || gr_info.fj != 0) {
            int sb18lim = gr_info.nty != 0 && gr_info.fj != 0 && gr_info.gmd == 2 ? 18 : 558;
            for (int sb18 = 0; sb18 < sb18lim; sb18 += 18) {
                for (int ss = 0; ss < 8; ++ss) {
                    int src_idx1 = sb18 + 17 - ss;
                    int src_idx2 = sb18 + 18 + ss;
                    float bu = this.gmk[src_idx1];
                    float bd = this.gmk[src_idx2];
                    this.gmk[src_idx1] = bu * oty[ss] - bd * omm[ss];
                    this.gmk[src_idx2] = bd * oty[ss] + bu * omm[ss];
                }
            }
        }
    }

    private void ev(int ch, int gr) {
        ScalefacData gr_info = this.bqy.t[ch].nt[gr];
        for (int sb18 = 0; sb18 < 576; sb18 += 18) {
            int cc;
            int bt = gr_info.nty != 0 && gr_info.fj != 0 && sb18 < 36 ? 0 : gr_info.gmd;
            float[] tsOut = this.gmk;
            for (cc = 0; cc < 18; ++cc) {
                this.cwz[cc] = tsOut[cc + sb18];
            }
            this.wrt(this.cwz, this.nvi, bt);
            for (cc = 0; cc < 18; ++cc) {
                tsOut[cc + sb18] = this.cwz[cc];
            }
            float[][] prvblk = this.tkk;
            tsOut[0 + sb18] = this.nvi[0] + prvblk[ch][sb18 + 0];
            prvblk[ch][sb18 + 0] = this.nvi[18];
            tsOut[1 + sb18] = this.nvi[1] + prvblk[ch][sb18 + 1];
            prvblk[ch][sb18 + 1] = this.nvi[19];
            tsOut[2 + sb18] = this.nvi[2] + prvblk[ch][sb18 + 2];
            prvblk[ch][sb18 + 2] = this.nvi[20];
            tsOut[3 + sb18] = this.nvi[3] + prvblk[ch][sb18 + 3];
            prvblk[ch][sb18 + 3] = this.nvi[21];
            tsOut[4 + sb18] = this.nvi[4] + prvblk[ch][sb18 + 4];
            prvblk[ch][sb18 + 4] = this.nvi[22];
            tsOut[5 + sb18] = this.nvi[5] + prvblk[ch][sb18 + 5];
            prvblk[ch][sb18 + 5] = this.nvi[23];
            tsOut[6 + sb18] = this.nvi[6] + prvblk[ch][sb18 + 6];
            prvblk[ch][sb18 + 6] = this.nvi[24];
            tsOut[7 + sb18] = this.nvi[7] + prvblk[ch][sb18 + 7];
            prvblk[ch][sb18 + 7] = this.nvi[25];
            tsOut[8 + sb18] = this.nvi[8] + prvblk[ch][sb18 + 8];
            prvblk[ch][sb18 + 8] = this.nvi[26];
            tsOut[9 + sb18] = this.nvi[9] + prvblk[ch][sb18 + 9];
            prvblk[ch][sb18 + 9] = this.nvi[27];
            tsOut[10 + sb18] = this.nvi[10] + prvblk[ch][sb18 + 10];
            prvblk[ch][sb18 + 10] = this.nvi[28];
            tsOut[11 + sb18] = this.nvi[11] + prvblk[ch][sb18 + 11];
            prvblk[ch][sb18 + 11] = this.nvi[29];
            tsOut[12 + sb18] = this.nvi[12] + prvblk[ch][sb18 + 12];
            prvblk[ch][sb18 + 12] = this.nvi[30];
            tsOut[13 + sb18] = this.nvi[13] + prvblk[ch][sb18 + 13];
            prvblk[ch][sb18 + 13] = this.nvi[31];
            tsOut[14 + sb18] = this.nvi[14] + prvblk[ch][sb18 + 14];
            prvblk[ch][sb18 + 14] = this.nvi[32];
            tsOut[15 + sb18] = this.nvi[15] + prvblk[ch][sb18 + 15];
            prvblk[ch][sb18 + 15] = this.nvi[33];
            tsOut[16 + sb18] = this.nvi[16] + prvblk[ch][sb18 + 16];
            prvblk[ch][sb18 + 16] = this.nvi[34];
            tsOut[17 + sb18] = this.nvi[17] + prvblk[ch][sb18 + 17];
            prvblk[ch][sb18 + 17] = this.nvi[35];
        }
    }

    private void txo() {
        for (int sb = 0; sb < 18; ++sb) {
            for (int ss = 0; ss < 18; ss += 3) {
                this.pybz[0][sb][ss] = (this.pybz[0][sb][ss] + this.pybz[1][sb][ss]) * 0.5f;
                this.pybz[0][sb][ss + 1] = (this.pybz[0][sb][ss + 1] + this.pybz[1][sb][ss + 1]) * 0.5f;
                this.pybz[0][sb][ss + 2] = (this.pybz[0][sb][ss + 2] + this.pybz[1][sb][ss + 2]) * 0.5f;
            }
        }
    }

    public void wrt(float[] in, float[] out, int block_type) {
        float tmpf_17 = 0.0f;
        float tmpf_16 = 0.0f;
        float tmpf_15 = 0.0f;
        float tmpf_14 = 0.0f;
        float tmpf_13 = 0.0f;
        float tmpf_12 = 0.0f;
        float tmpf_11 = 0.0f;
        float tmpf_10 = 0.0f;
        float tmpf_9 = 0.0f;
        float tmpf_8 = 0.0f;
        float tmpf_7 = 0.0f;
        float tmpf_6 = 0.0f;
        float tmpf_5 = 0.0f;
        float tmpf_4 = 0.0f;
        float tmpf_3 = 0.0f;
        float tmpf_2 = 0.0f;
        float tmpf_1 = 0.0f;
        float tmpf_0 = 0.0f;
        if (block_type == 2) {
            out[0] = 0.0f;
            out[1] = 0.0f;
            out[2] = 0.0f;
            out[3] = 0.0f;
            out[4] = 0.0f;
            out[5] = 0.0f;
            out[6] = 0.0f;
            out[7] = 0.0f;
            out[8] = 0.0f;
            out[9] = 0.0f;
            out[10] = 0.0f;
            out[11] = 0.0f;
            out[12] = 0.0f;
            out[13] = 0.0f;
            out[14] = 0.0f;
            out[15] = 0.0f;
            out[16] = 0.0f;
            out[17] = 0.0f;
            out[18] = 0.0f;
            out[19] = 0.0f;
            out[20] = 0.0f;
            out[21] = 0.0f;
            out[22] = 0.0f;
            out[23] = 0.0f;
            out[24] = 0.0f;
            out[25] = 0.0f;
            out[26] = 0.0f;
            out[27] = 0.0f;
            out[28] = 0.0f;
            out[29] = 0.0f;
            out[30] = 0.0f;
            out[31] = 0.0f;
            out[32] = 0.0f;
            out[33] = 0.0f;
            out[34] = 0.0f;
            out[35] = 0.0f;
            int six_i = 0;
            for (int i = 0; i < 3; ++i) {
                in[15 + i] = in[15 + i] + in[12 + i];
                in[12 + i] = in[12 + i] + in[9 + i];
                in[9 + i] = in[9 + i] + in[6 + i];
                in[6 + i] = in[6 + i] + in[3 + i];
                in[3 + i] = in[3 + i] + in[0 + i];
                in[15 + i] = in[15 + i] + in[9 + i];
                in[9 + i] = in[9 + i] + in[3 + i];
                float pp2 = in[12 + i] * 0.5f;
                float pp1 = in[6 + i] * 0.8660254f;
                float sum = in[0 + i] + pp2;
                tmpf_1 = in[0 + i] - in[12 + i];
                tmpf_0 = sum + pp1;
                tmpf_2 = sum - pp1;
                pp2 = in[15 + i] * 0.5f;
                pp1 = in[9 + i] * 0.8660254f;
                sum = in[3 + i] + pp2;
                tmpf_4 = in[3 + i] - in[15 + i];
                tmpf_5 = sum + pp1;
                tmpf_3 = sum - pp1;
                tmpf_3 *= 1.9318516f;
                float save = tmpf_0;
                tmpf_0 += (tmpf_5 *= 0.5176381f);
                tmpf_5 = save - tmpf_5;
                save = tmpf_1;
                tmpf_1 += (tmpf_4 *= 0.70710677f);
                tmpf_4 = save - tmpf_4;
                save = tmpf_2;
                tmpf_2 += tmpf_3;
                tmpf_3 = save - tmpf_3;
                tmpf_0 *= 0.5043145f;
                tmpf_1 *= 0.5411961f;
                tmpf_2 *= 0.6302362f;
                tmpf_3 *= 0.8213398f;
                tmpf_4 *= 1.306563f;
                tmpf_5 *= 3.830649f;
                tmpf_8 = -tmpf_0 * 0.7933533f;
                tmpf_9 = -tmpf_0 * 0.6087614f;
                tmpf_7 = -tmpf_1 * 0.9238795f;
                tmpf_10 = -tmpf_1 * 0.38268343f;
                tmpf_6 = -tmpf_2 * 0.9914449f;
                tmpf_11 = -tmpf_2 * 0.13052619f;
                tmpf_0 = tmpf_3;
                tmpf_1 = tmpf_4 * 0.38268343f;
                tmpf_2 = tmpf_5 * 0.6087614f;
                tmpf_3 = -tmpf_5 * 0.7933533f;
                tmpf_4 = -tmpf_4 * 0.9238795f;
                tmpf_5 = -tmpf_0 * 0.9914449f;
                out[six_i + 6] = out[six_i + 6] + (tmpf_0 *= 0.13052619f);
                out[six_i + 7] = out[six_i + 7] + tmpf_1;
                out[six_i + 8] = out[six_i + 8] + tmpf_2;
                out[six_i + 9] = out[six_i + 9] + tmpf_3;
                out[six_i + 10] = out[six_i + 10] + tmpf_4;
                out[six_i + 11] = out[six_i + 11] + tmpf_5;
                out[six_i + 12] = out[six_i + 12] + tmpf_6;
                out[six_i + 13] = out[six_i + 13] + tmpf_7;
                out[six_i + 14] = out[six_i + 14] + tmpf_8;
                out[six_i + 15] = out[six_i + 15] + tmpf_9;
                out[six_i + 16] = out[six_i + 16] + tmpf_10;
                out[six_i + 17] = out[six_i + 17] + tmpf_11;
                six_i += 6;
            }
        } else {
            in[17] = in[17] + in[16];
            in[16] = in[16] + in[15];
            in[15] = in[15] + in[14];
            in[14] = in[14] + in[13];
            in[13] = in[13] + in[12];
            in[12] = in[12] + in[11];
            in[11] = in[11] + in[10];
            in[10] = in[10] + in[9];
            in[9] = in[9] + in[8];
            in[8] = in[8] + in[7];
            in[7] = in[7] + in[6];
            in[6] = in[6] + in[5];
            in[5] = in[5] + in[4];
            in[4] = in[4] + in[3];
            in[3] = in[3] + in[2];
            in[2] = in[2] + in[1];
            in[1] = in[1] + in[0];
            in[17] = in[17] + in[15];
            in[15] = in[15] + in[13];
            in[13] = in[13] + in[11];
            in[11] = in[11] + in[9];
            in[9] = in[9] + in[7];
            in[7] = in[7] + in[5];
            in[5] = in[5] + in[3];
            in[3] = in[3] + in[1];
            float i00 = in[0] + in[0];
            float iip12 = i00 + in[12];
            float tmp0 = iip12 + in[4] * 1.8793852f + in[8] * 1.5320889f + in[16] * 0.34729636f;
            float tmp1 = i00 + in[4] - in[8] - in[12] - in[12] - in[16];
            float tmp2 = iip12 - in[4] * 0.34729636f - in[8] * 1.8793852f + in[16] * 1.5320889f;
            float tmp3 = iip12 - in[4] * 1.5320889f + in[8] * 0.34729636f - in[16] * 1.8793852f;
            float tmp4 = in[0] - in[4] + in[8] - in[12] + in[16];
            float i66_ = in[6] * 1.7320508f;
            float tmp0_ = in[2] * 1.9696155f + i66_ + in[10] * 1.2855753f + in[14] * 0.6840403f;
            float tmp1_ = (in[2] - in[10] - in[14]) * 1.7320508f;
            float tmp2_ = in[2] * 1.2855753f - i66_ - in[10] * 0.6840403f + in[14] * 1.9696155f;
            float tmp3_ = in[2] * 0.6840403f - i66_ + in[10] * 1.9696155f - in[14] * 1.2855753f;
            float i0 = in[1] + in[1];
            float i0p12 = i0 + in[13];
            float tmp0o = i0p12 + in[5] * 1.8793852f + in[9] * 1.5320889f + in[17] * 0.34729636f;
            float tmp1o = i0 + in[5] - in[9] - in[13] - in[13] - in[17];
            float tmp2o = i0p12 - in[5] * 0.34729636f - in[9] * 1.8793852f + in[17] * 1.5320889f;
            float tmp3o = i0p12 - in[5] * 1.5320889f + in[9] * 0.34729636f - in[17] * 1.8793852f;
            float tmp4o = (in[1] - in[5] + in[9] - in[13] + in[17]) * 0.70710677f;
            float i6_ = in[7] * 1.7320508f;
            float tmp0_o = in[3] * 1.9696155f + i6_ + in[11] * 1.2855753f + in[15] * 0.6840403f;
            float tmp1_o = (in[3] - in[11] - in[15]) * 1.7320508f;
            float tmp2_o = in[3] * 1.2855753f - i6_ - in[11] * 0.6840403f + in[15] * 1.9696155f;
            float tmp3_o = in[3] * 0.6840403f - i6_ + in[11] * 1.9696155f - in[15] * 1.2855753f;
            float e = tmp0 + tmp0_;
            float o = (tmp0o + tmp0_o) * 0.5019099f;
            tmpf_0 = e + o;
            tmpf_17 = e - o;
            e = tmp1 + tmp1_;
            o = (tmp1o + tmp1_o) * 0.5176381f;
            tmpf_1 = e + o;
            tmpf_16 = e - o;
            e = tmp2 + tmp2_;
            o = (tmp2o + tmp2_o) * 0.55168897f;
            tmpf_2 = e + o;
            tmpf_15 = e - o;
            e = tmp3 + tmp3_;
            o = (tmp3o + tmp3_o) * 0.61038727f;
            tmpf_3 = e + o;
            tmpf_14 = e - o;
            tmpf_4 = tmp4 + tmp4o;
            tmpf_13 = tmp4 - tmp4o;
            e = tmp3 - tmp3_;
            o = (tmp3o - tmp3_o) * 0.8717234f;
            tmpf_5 = e + o;
            tmpf_12 = e - o;
            e = tmp2 - tmp2_;
            o = (tmp2o - tmp2_o) * 1.1831008f;
            tmpf_6 = e + o;
            tmpf_11 = e - o;
            e = tmp1 - tmp1_;
            o = (tmp1o - tmp1_o) * 1.9318516f;
            tmpf_7 = e + o;
            tmpf_10 = e - o;
            e = tmp0 - tmp0_;
            o = (tmp0o - tmp0_o) * 5.7368565f;
            tmpf_8 = e + o;
            tmpf_9 = e - o;
            float[] win_bt = yfg[block_type];
            out[0] = -tmpf_9 * win_bt[0];
            out[1] = -tmpf_10 * win_bt[1];
            out[2] = -tmpf_11 * win_bt[2];
            out[3] = -tmpf_12 * win_bt[3];
            out[4] = -tmpf_13 * win_bt[4];
            out[5] = -tmpf_14 * win_bt[5];
            out[6] = -tmpf_15 * win_bt[6];
            out[7] = -tmpf_16 * win_bt[7];
            out[8] = -tmpf_17 * win_bt[8];
            out[9] = tmpf_17 * win_bt[9];
            out[10] = tmpf_16 * win_bt[10];
            out[11] = tmpf_15 * win_bt[11];
            out[12] = tmpf_14 * win_bt[12];
            out[13] = tmpf_13 * win_bt[13];
            out[14] = tmpf_12 * win_bt[14];
            out[15] = tmpf_11 * win_bt[15];
            out[16] = tmpf_10 * win_bt[16];
            out[17] = tmpf_9 * win_bt[17];
            out[18] = tmpf_8 * win_bt[18];
            out[19] = tmpf_7 * win_bt[19];
            out[20] = tmpf_6 * win_bt[20];
            out[21] = tmpf_5 * win_bt[21];
            out[22] = tmpf_4 * win_bt[22];
            out[23] = tmpf_3 * win_bt[23];
            out[24] = tmpf_2 * win_bt[24];
            out[25] = tmpf_1 * win_bt[25];
            out[26] = tmpf_0 * win_bt[26];
            out[27] = tmpf_0 * win_bt[27];
            out[28] = tmpf_1 * win_bt[28];
            out[29] = tmpf_2 * win_bt[29];
            out[30] = tmpf_3 * win_bt[30];
            out[31] = tmpf_4 * win_bt[31];
            out[32] = tmpf_5 * win_bt[32];
            out[33] = tmpf_6 * win_bt[33];
            out[34] = tmpf_7 * win_bt[34];
            out[35] = tmpf_8 * win_bt[35];
        }
    }

    private static float[] ogb() {
        float[] t43 = new float[8192];
        double d43 = 1.3333333333333333;
        for (int i = 0; i < 8192; ++i) {
            t43[i] = (float)Math.pow(i, 1.3333333333333333);
        }
        return t43;
    }

    static int[] eiy(int[] scalefac_band) {
        int j = 0;
        int[] ix = new int[576];
        for (int sfb = 0; sfb < 13; ++sfb) {
            int start = scalefac_band[sfb];
            int end = scalefac_band[sfb + 1];
            for (int window = 0; window < 3; ++window) {
                for (int i = start; i < end; ++i) {
                    ix[3 * i + window] = j++;
                }
            }
        }
        return ix;
    }

    static {
        oty = new float[]{0.8574929f, 0.881742f, 0.94962865f, 0.9833146f, 0.9955178f, 0.9991606f, 0.9998992f, 0.99999315f};
        omm = new float[]{-0.51449573f, -0.47173196f, -0.31337744f, -0.1819132f, -0.09457419f, -0.040965583f, -0.014198569f, -0.0036999746f};
        yfg = new float[][]{{-0.016141215f, -0.05360318f, -0.100707136f, -0.16280818f, -0.5f, -0.38388735f, -0.6206114f, -1.1659756f, -3.8720753f, -4.225629f, -1.519529f, -0.97416484f, -0.73744076f, -1.2071068f, -0.5163616f, -0.45426053f, -0.40715656f, -0.3696946f, -0.3387627f, -0.31242222f, -0.28939587f, -0.26880082f, -0.5f, -0.23251417f, -0.21596715f, -0.20004979f, -0.18449493f, -0.16905846f, -0.15350361f, -0.13758625f, -0.12103922f, -0.20710678f, -0.084752575f, -0.06415752f, -0.041131172f, -0.014790705f}, {-0.016141215f, -0.05360318f, -0.100707136f, -0.16280818f, -0.5f, -0.38388735f, -0.6206114f, -1.1659756f, -3.8720753f, -4.225629f, -1.519529f, -0.97416484f, -0.73744076f, -1.2071068f, -0.5163616f, -0.45426053f, -0.40715656f, -0.3696946f, -0.33908543f, -0.3151181f, -0.29642227f, -0.28184548f, -0.5411961f, -0.2621323f, -0.25387916f, -0.2329629f, -0.19852729f, -0.15233535f, -0.0964964f, -0.03342383f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, {-0.0483008f, -0.15715657f, -0.28325045f, -0.42953748f, -1.2071068f, -0.8242648f, -1.1451749f, -1.769529f, -4.5470223f, -3.489053f, -0.7329629f, -0.15076515f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -0.15076514f, -0.7329629f, -3.489053f, -4.5470223f, -1.769529f, -1.1451749f, -0.8313774f, -1.306563f, -0.54142016f, -0.46528974f, -0.4106699f, -0.3700468f, -0.3387627f, -0.31242222f, -0.28939587f, -0.26880082f, -0.5f, -0.23251417f, -0.21596715f, -0.20004979f, -0.18449493f, -0.16905846f, -0.15350361f, -0.13758625f, -0.12103922f, -0.20710678f, -0.084752575f, -0.06415752f, -0.041131172f, -0.014790705f}};
        rqa = new int[][][]{new int[][]{{6, 5, 5, 5}, {9, 9, 9, 9}, {6, 9, 9, 9}}, new int[][]{{6, 5, 7, 3}, {9, 9, 12, 6}, {6, 9, 12, 6}}, new int[][]{{11, 10, 0, 0}, {18, 18, 0, 0}, {15, 18, 0, 0}}, new int[][]{{7, 7, 7, 0}, {12, 12, 12, 0}, {6, 15, 12, 0}}, new int[][]{{6, 6, 6, 3}, {12, 9, 9, 6}, {6, 12, 9, 6}}, new int[][]{{8, 8, 5, 0}, {15, 12, 9, 0}, {6, 18, 9, 0}}};
    }
}

